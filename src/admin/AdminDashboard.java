package admin;

import home.HomePage;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class AdminDashboard extends JFrame {

    public AdminDashboard() {
        setTitle("Admin Dashboard");
        setSize(500, 400); // Smaller fixed size
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Color skyBlue = new Color(135, 206, 235);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(skyBlue);

        // Header Panel with gradient background
        JPanel headerPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                Color color1 = new Color(58, 123, 213);
                Color color2 = new Color(0, 210, 255);
                GradientPaint gp = new GradientPaint(0, 0, color1, getWidth(), getHeight(), color2);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        headerPanel.setPreferredSize(new Dimension(0, 70));
        JLabel heading = new JLabel("Admin Dashboard", JLabel.CENTER);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 28));
        heading.setForeground(Color.WHITE);
        headerPanel.add(heading);

        // Button Panel with smaller padding
        JPanel buttonPanel = new JPanel(new GridLayout(2, 1, 20, 20));
        buttonPanel.setOpaque(false);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(40, 80, 40, 80));

        JButton manageDoctorsBtn = createStyledGreenButton("Manage Doctors");
        manageDoctorsBtn.addActionListener(e -> new ManageDoctorsDashboard());

        JButton logoutBtn = createStyledRedButton("Logout");
        logoutBtn.addActionListener(e -> {
            dispose();
            JOptionPane.showMessageDialog(null, "You have been logged out.");
            new HomePage();
        });

        buttonPanel.add(manageDoctorsBtn);
        buttonPanel.add(logoutBtn);

        // Footer Panel
        JPanel footerPanel = new JPanel();
        footerPanel.setBackground(skyBlue);
        JLabel footer = new JLabel("© 2025 E-Health Care System", JLabel.CENTER);
        footer.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        footer.setForeground(Color.DARK_GRAY);
        footerPanel.add(footer);

        // Assemble layout
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(buttonPanel, BorderLayout.CENTER);
        mainPanel.add(footerPanel, BorderLayout.SOUTH);

        setContentPane(mainPanel);
        setVisible(true);
    }

    private JButton createStyledGreenButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 20));
        button.setBackground(new Color(144, 238, 144));
        button.setForeground(Color.BLACK);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(15, 30, 15, 30));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(new Color(102, 205, 102));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(new Color(144, 238, 144));
            }
        });

        return button;
    }

    private JButton createStyledRedButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 20));
        button.setBackground(Color.RED);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(15, 30, 15, 30));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(new Color(200, 0, 0));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(Color.RED);
            }
        });

        return button;
    }
}
