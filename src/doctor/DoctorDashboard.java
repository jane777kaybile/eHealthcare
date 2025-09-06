package doctor;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class DoctorDashboard extends JFrame {

    private String email;
    private JTable appointmentsTable;
    private DefaultTableModel tableModel;

    public DoctorDashboard(String email) {
        this.email = email;

        setTitle("Doctor Dashboard");
        setSize(900, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Table columns
        String[] columns = {"Appointment ID", "Patient Name", "Details"};
        tableModel = new DefaultTableModel(columns, 0);
        appointmentsTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(appointmentsTable);
        add(scrollPane, BorderLayout.CENTER);

        // Buttons panel
        JPanel bottomPanel = new JPanel();

        JButton viewHistoryBtn = new JButton("View Medical History");
        viewHistoryBtn.addActionListener(e -> showMedicalHistory());
        bottomPanel.add(viewHistoryBtn);

        JButton viewSymptomsBtn = new JButton("View Current Symptoms");
        viewSymptomsBtn.addActionListener(e -> showCurrentSymptoms());
        bottomPanel.add(viewSymptomsBtn);

        JButton generateReportBtn = new JButton("Generate Report");
        generateReportBtn.addActionListener(e -> openGenerateReportForm());
        bottomPanel.add(generateReportBtn);

        add(bottomPanel, BorderLayout.SOUTH);

        loadAppointments();
        setVisible(true);
    }

    private void loadAppointments() {
        try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/e-health-care", "root", "")) {
            String query = "SELECT id, patient_name, details FROM appointments WHERE doctor_email = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();

            tableModel.setRowCount(0); // Clear table

            while (rs.next()) {
                Object[] row = {
                        rs.getInt("id"),
                        rs.getString("patient_name"),
                        rs.getString("details")
                };
                tableModel.addRow(row);
            }

            rs.close();
            ps.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading appointments: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void showMedicalHistory() {
        int selectedRow = appointmentsTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select an appointment.");
            return;
        }

        String patientName = (String) tableModel.getValueAt(selectedRow, 1);

        try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/e-health-care", "root", "")) {
            String query = "SELECT * FROM medical_history WHERE patient_name = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, patientName);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                StringBuilder history = new StringBuilder();
                history.append("Patient Name: ").append(rs.getString("patient_name")).append("\n");
                history.append("DOB: ").append(rs.getString("dob")).append("\n");
                history.append("Gender: ").append(rs.getString("gender")).append("\n");
                history.append("Contact Info: ").append(rs.getString("contact_info")).append("\n");
                history.append("Past Conditions: ").append(rs.getString("past_conditions")).append("\n");
                history.append("Surgeries: ").append(rs.getString("surgeries")).append("\n");
                history.append("Allergies: ").append(rs.getString("allergies")).append("\n");
                history.append("Medications: ").append(rs.getString("medications")).append("\n");
                history.append("Smoking: ").append(rs.getString("smoking")).append("\n");
                history.append("Alcohol: ").append(rs.getString("alcohol")).append("\n");
                history.append("Exercise: ").append(rs.getString("exercise")).append("\n");
                history.append("Family History: ").append(rs.getString("family_history")).append("\n");

                JTextArea historyArea = new JTextArea(history.toString());
                historyArea.setEditable(false);
                historyArea.setLineWrap(true);
                historyArea.setWrapStyleWord(true);

                JScrollPane scrollPane = new JScrollPane(historyArea);
                scrollPane.setPreferredSize(new Dimension(550, 350));

                JOptionPane.showMessageDialog(this, scrollPane, "Medical History", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "No medical history found for this patient.");
            }

            rs.close();
            ps.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error fetching medical history: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void showCurrentSymptoms() {
        int selectedRow = appointmentsTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select an appointment.");
            return;
        }

        String patientName = (String) tableModel.getValueAt(selectedRow, 1);

        try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/e-health-care", "root", "")) {
            String query = "SELECT id, patient_name, age, email, problem, symptoms FROM current_symptoms WHERE patient_name = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, patientName);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                StringBuilder symptoms = new StringBuilder();
                symptoms.append("Patient Name: ").append(rs.getString("patient_name")).append("\n");
                symptoms.append("Age: ").append(rs.getInt("age")).append("\n");
                symptoms.append("Email: ").append(rs.getString("email")).append("\n");
                symptoms.append("Problem: ").append(rs.getString("problem")).append("\n");
                symptoms.append("Symptoms: ").append(rs.getString("symptoms")).append("\n");

                JTextArea symptomsArea = new JTextArea(symptoms.toString());
                symptomsArea.setEditable(false);
                symptomsArea.setLineWrap(true);
                symptomsArea.setWrapStyleWord(true);

                JScrollPane scrollPane = new JScrollPane(symptomsArea);
                scrollPane.setPreferredSize(new Dimension(500, 300));

                JOptionPane.showMessageDialog(this, scrollPane, "Current Symptoms", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "No current symptoms found for this patient.");
            }

            rs.close();
            ps.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error fetching current symptoms: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void openGenerateReportForm() {
        int selectedRow = appointmentsTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select an appointment to generate a report.");
            return;
        }

        String patientName = (String) tableModel.getValueAt(selectedRow, 1);

        // Create a dialog for prescribing medicine
        JDialog reportDialog = new JDialog(this, "Generate Prescription Report", true);
        reportDialog.setSize(400, 300);
        reportDialog.setLocationRelativeTo(this);
        reportDialog.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;
        reportDialog.add(new JLabel("Patient Name:"), gbc);

        gbc.gridx = 1;
        JTextField patientNameField = new JTextField(patientName);
        patientNameField.setEditable(false);
        reportDialog.add(patientNameField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        reportDialog.add(new JLabel("Medicine Prescribed:"), gbc);

        gbc.gridx = 1;
        JTextArea medicineArea = new JTextArea(5, 20);
        JScrollPane medicineScroll = new JScrollPane(medicineArea);
        reportDialog.add(medicineScroll, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        JButton submitBtn = new JButton("Submit Prescription");
        reportDialog.add(submitBtn, gbc);

        submitBtn.addActionListener(e -> {
            String prescription = medicineArea.getText().trim();
            if (prescription.isEmpty()) {
                JOptionPane.showMessageDialog(reportDialog, "Please enter the prescription.");
                return;
            }

            // Save the prescription to DB or just show success message (You can expand DB schema for prescriptions)
            try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/e-health-care", "root", "")) {
                String insertQuery = "INSERT INTO prescriptions (patient_name, doctor_email, prescription_text, created_at) VALUES (?, ?, ?, NOW())";
                PreparedStatement ps = con.prepareStatement(insertQuery);
                ps.setString(1, patientName);
                ps.setString(2, email);
                ps.setString(3, prescription);
                ps.executeUpdate();
                ps.close();

                JOptionPane.showMessageDialog(reportDialog, "Prescription saved successfully.");
                reportDialog.dispose();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(reportDialog, "Error saving prescription: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        reportDialog.setVisible(true);
    }

    public void refreshAppointments() {
        loadAppointments();
    }
}
