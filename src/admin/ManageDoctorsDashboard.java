package admin;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.File;
import java.sql.*;

public class ManageDoctorsDashboard extends JFrame {

    JTable doctorsTable;
    DefaultTableModel tableModel;

    public ManageDoctorsDashboard() {
        setTitle("Manage Doctors");
        setSize(1000, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // Gradient Header
        JPanel headerPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                Color c1 = new Color(102, 255, 204);
                Color c2 = new Color(51, 153, 255);
                GradientPaint gp = new GradientPaint(0, 0, c1, getWidth(), getHeight(), c2);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        headerPanel.setPreferredSize(new Dimension(0, 60));
        JLabel titleLabel = new JLabel("Manage Doctors Dashboard", JLabel.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel);
        add(headerPanel, BorderLayout.NORTH);

        // Doctor Table
        tableModel = new DefaultTableModel(new Object[]{
                "ID", "Name", "Email", "Specialization", "License No.", "Status", "CV (PDF)", "Available Timings"
        }, 0);
        doctorsTable = new JTable(tableModel);
        doctorsTable.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        doctorsTable.setRowHeight(25);
        doctorsTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        doctorsTable.setSelectionBackground(new Color(204, 255, 204));

        // Alternate row color
        doctorsTable.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            private final Color evenColor = new Color(245, 255, 250);
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                                                           boolean isSelected, boolean hasFocus, int row, int column) {
                final Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                c.setBackground(row % 2 == 0 ? evenColor : Color.WHITE);
                return c;
            }
        });

        // Open PDF on clicking CV column
        doctorsTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int row = doctorsTable.rowAtPoint(evt.getPoint());
                int col = doctorsTable.columnAtPoint(evt.getPoint());
                if (col == 6) { // CV (PDF) column index
                    String filePath = (String) tableModel.getValueAt(row, col);
                    if (filePath != null && !filePath.trim().isEmpty()) {
                        try {
                            File pdfFile = new File(filePath);
                            if (pdfFile.exists()) {
                                if (Desktop.isDesktopSupported()) {
                                    Desktop.getDesktop().open(pdfFile);
                                } else {
                                    showError("Desktop is not supported on this system.");
                                }
                            } else {
                                showError("PDF file not found: " + filePath);
                            }
                        } catch (Exception ex) {
                            showError("Error opening PDF: " + ex.getMessage());
                        }
                    } else {
                        showError("No CV uploaded.");
                    }
                }
            }
        });

        JScrollPane scrollPane = new JScrollPane(doctorsTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        add(scrollPane, BorderLayout.CENTER);

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        buttonPanel.setBorder(new EmptyBorder(10, 10, 20, 10));

        JButton approveBtn = createStyledButton("Approve");
        JButton removeBtn = createStyledButton("Remove");
        JButton addBtn = createStyledButton("Add");
        JButton updateBtn = createStyledButton("Update");

        buttonPanel.add(approveBtn);
        buttonPanel.add(removeBtn);
        buttonPanel.add(addBtn);
        buttonPanel.add(updateBtn);

        add(buttonPanel, BorderLayout.SOUTH);

        // Load data
        loadDoctorData();

        // Actions
        approveBtn.addActionListener(e -> approveDoctor());
        removeBtn.addActionListener(e -> removeDoctor());
        addBtn.addActionListener(e -> JOptionPane.showMessageDialog(this, "Add Doctor feature to be implemented."));
        updateBtn.addActionListener(e -> updateDoctor());

        setVisible(true);
    }

    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBackground(new Color(144, 238, 144));
        button.setForeground(Color.BLACK);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createLineBorder(new Color(0, 153, 76)));
        button.setPreferredSize(new Dimension(100, 35));

        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(102, 255, 178));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(144, 238, 144));
            }
        });

        return button;
    }

    private void loadDoctorData() {
        tableModel.setRowCount(0);
        try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/e-health-care", "root", "")) {
            String query = "SELECT id, name, email, specialization, license_number, status, pdf_path, available_timings FROM doctor_registration";
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                tableModel.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("specialization"),
                        rs.getString("license_number"),
                        rs.getString("status"),
                        rs.getString("pdf_path"),
                        rs.getString("available_timings")
                });
            }
        } catch (SQLException e) {
            showError("Error loading doctor data: " + e.getMessage());
        }
    }

    private void approveDoctor() {
        int row = doctorsTable.getSelectedRow();
        if (row == -1) {
            showError("Please select a doctor to approve.");
            return;
        }
        int id = (int) tableModel.getValueAt(row, 0);
        try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/e-health-care", "root", "")) {
            String query = "UPDATE doctor_registration SET status = 'approved' WHERE id = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, id);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Doctor approved successfully.");
            loadDoctorData();
        } catch (SQLException e) {
            showError("Error approving doctor: " + e.getMessage());
        }
    }

    private void removeDoctor() {
        int row = doctorsTable.getSelectedRow();
        if (row == -1) {
            showError("Please select a doctor to remove.");
            return;
        }
        int id = (int) tableModel.getValueAt(row, 0);
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to remove this doctor?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/e-health-care", "root", "")) {
                String query = "DELETE FROM doctor_registration WHERE id = ?";
                PreparedStatement ps = con.prepareStatement(query);
                ps.setInt(1, id);
                ps.executeUpdate();
                JOptionPane.showMessageDialog(this, "Doctor removed successfully.");
                loadDoctorData();
            } catch (SQLException e) {
                showError("Error removing doctor: " + e.getMessage());
            }
        }
    }

    private void updateDoctor() {
        int row = doctorsTable.getSelectedRow();
        if (row == -1) {
            showError("Please select a doctor to update.");
            return;
        }

        int id = (int) tableModel.getValueAt(row, 0);
        String currentName = (String) tableModel.getValueAt(row, 1);
        String currentEmail = (String) tableModel.getValueAt(row, 2);
        String currentSpecialization = (String) tableModel.getValueAt(row, 3);
        String currentLicense = (String) tableModel.getValueAt(row, 4);

        JTextField nameField = new JTextField(currentName);
        JTextField emailField = new JTextField(currentEmail);
        JTextField specializationField = new JTextField(currentSpecialization);
        JTextField licenseField = new JTextField(currentLicense);

        JPanel panel = new JPanel(new GridLayout(0, 1, 5, 5));
        panel.add(new JLabel("Name:"));
        panel.add(nameField);
        panel.add(new JLabel("Email:"));
        panel.add(emailField);
        panel.add(new JLabel("Specialization:"));
        panel.add(specializationField);
        panel.add(new JLabel("License No.:"));
        panel.add(licenseField);

        int result = JOptionPane.showConfirmDialog(this, panel, "Update Doctor", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (result == JOptionPane.OK_OPTION) {
            try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/e-health-care", "root", "")) {
                String updateQuery = "UPDATE doctor_registration SET name = ?, email = ?, specialization = ?, license_number = ? WHERE id = ?";
                PreparedStatement ps = con.prepareStatement(updateQuery);
                ps.setString(1, nameField.getText());
                ps.setString(2, emailField.getText());
                ps.setString(3, specializationField.getText());
                ps.setString(4, licenseField.getText());
                ps.setInt(5, id);
                ps.executeUpdate();
                JOptionPane.showMessageDialog(this, "Doctor updated successfully.");
                loadDoctorData();
            } catch (SQLException e) {
                showError("Error updating doctor: " + e.getMessage());
            }
        }
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ManageDoctorsDashboard::new);
    }
}
