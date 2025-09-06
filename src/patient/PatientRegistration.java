package patient;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.*;

public class PatientRegistration extends JFrame {
    private JTextField nameField, ageField, emailField, phoneField;
    private JComboBox<String> genderBox;
    private JPasswordField passwordField;

    public PatientRegistration() {
        setTitle("Patient Registration");
        setSize(400, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(8, 2, 10, 10));

        nameField = new JTextField();
        ageField = new JTextField();
        emailField = new JTextField();
        phoneField = new JTextField();
        passwordField = new JPasswordField();
        genderBox = new JComboBox<>(new String[]{"Male", "Female", "Other"});

        add(new JLabel("Full Name:"));
        add(nameField);
        add(new JLabel("Age:"));
        add(ageField);
        add(new JLabel("Gender:"));
        add(genderBox);
        add(new JLabel("Email:"));
        add(emailField);
        add(new JLabel("Phone:"));
        add(phoneField);
        add(new JLabel("Password:"));
        add(passwordField);

        JButton registerBtn = new JButton("Register");
        registerBtn.addActionListener(this::handleRegistration);
        add(new JLabel());  // Placeholder
        add(registerBtn);

        JButton loginBtn = new JButton("Already Registered? Login");
        loginBtn.addActionListener(this::handleLogin);
        add(new JLabel());  // Placeholder
        add(loginBtn);

        setVisible(true);
    }

    private void handleRegistration(ActionEvent e) {
        String name = nameField.getText().trim();
        String age = ageField.getText().trim();
        String gender = (String) genderBox.getSelectedItem();
        String email = emailField.getText().trim();
        String phone = phoneField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();

        if (name.isEmpty() || age.isEmpty() || email.isEmpty() || phone.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required.", "Input Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            int ageNum = Integer.parseInt(age);
            if (ageNum <= 0) {
                JOptionPane.showMessageDialog(this, "Age must be a positive number.", "Input Error", JOptionPane.WARNING_MESSAGE);
                return;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Age must be a valid number.", "Input Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/e-health-care", "root", "")) {
                String checkQuery = "SELECT * FROM patient_registration WHERE email = ?";
                try (PreparedStatement checkPs = con.prepareStatement(checkQuery)) {
                    checkPs.setString(1, email);
                    try (ResultSet rs = checkPs.executeQuery()) {
                        if (rs.next()) {
                            JOptionPane.showMessageDialog(this, "You are already registered. Please log in.", "Registration Error", JOptionPane.ERROR_MESSAGE);
                            return;
                        }
                    }
                }

                String patientId = "P" + System.currentTimeMillis();

                String insertQuery = "INSERT INTO patient_registration (patient_id, name, age, gender, email, phone, password) VALUES (?, ?, ?, ?, ?, ?, ?)";
                try (PreparedStatement ps = con.prepareStatement(insertQuery)) {
                    ps.setString(1, patientId);
                    ps.setString(2, name);
                    ps.setInt(3, Integer.parseInt(age));
                    ps.setString(4, gender);
                    ps.setString(5, email);
                    ps.setString(6, phone);
                    ps.setString(7, password); // Consider hashing in real apps

                    int rows = ps.executeUpdate();
                    if (rows > 0) {
                        JOptionPane.showMessageDialog(this, "Registration successful! Your Patient ID: " + patientId, "Success", JOptionPane.INFORMATION_MESSAGE);
                        dispose();
                        new PatientLogin(); // Go to login page
                    } else {
                        JOptionPane.showMessageDialog(this, "Registration failed. Please try again.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }

        } catch (ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(this, "JDBC Driver not found: " + ex.getMessage(), "Driver Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Database error: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleLogin(ActionEvent e) {
        dispose();
        new PatientLogin();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(PatientRegistration::new);
    }
}
