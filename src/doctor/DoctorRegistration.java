package doctor;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.util.regex.Pattern;

import static utils.CustomStyle.styleButton;

public class DoctorRegistration extends JFrame {
    JButton registerBtn, loginBtn;

    public DoctorRegistration() {
        setTitle("Doctor Portal");
        setSize(450, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel titleLabel = new JLabel("Doctor Portal", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(new Color(0, 102, 204));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        add(titleLabel, BorderLayout.NORTH);

        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(new Color(255, 255, 200));
        btnPanel.setLayout(new FlowLayout());
        registerBtn = new JButton("Register");
        loginBtn = new JButton("Login");

        stylePrimaryButton(registerBtn);
        stylePrimaryButton(loginBtn);

        btnPanel.add(registerBtn);
        btnPanel.add(loginBtn);

        add(btnPanel, BorderLayout.CENTER);
        getContentPane().setBackground(Color.white);

        registerBtn.addActionListener(e -> showRegistrationForm());
        loginBtn.addActionListener(e -> showLoginForm());

        setVisible(true);
    }

    private void stylePrimaryButton(JButton button) {
        button.setFont(new Font("Segoe UI", Font.BOLD, 16));
        button.setForeground(Color.WHITE);
        button.setBackground(new Color(0, 102, 204));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(Color.white, 2));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(120, 40));
    }

    private void styleSubmitButton(JButton button) {
        button.setFont(new Font("Segoe UI", Font.BOLD, 16));
        button.setForeground(Color.WHITE);
        button.setBackground(Color.RED);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(Color.white, 2));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(120, 40));
    }

    private boolean isValidEmail(String email) {
        return Pattern.matches("^[\\w-]+@[\\w-]+\\.[a-z]{2,}$", email);
    }

    private boolean isValidContact(String contact) {
        return contact.matches("\\d{10}");
    }

    private boolean isValidName(String name) {
        return name.matches("[a-zA-Z\\s]+$");
    }

    private boolean isValidExperience(String exp) {
        return exp.matches("\\d{1,2}");
    }

    private boolean isValidTimings(String timings) {
        return timings.matches("(\\d{1,2}-\\d{1,2}(AM|PM))|((\\d{1,2})(AM|PM)-(\\d{1,2})(AM|PM))");
    }

    private void showRegistrationForm() {
        JFrame regFrame = new JFrame("Doctor Registration");
        regFrame.setSize(520, 750);
        regFrame.setLocationRelativeTo(null);
        regFrame.setLayout(new GridBagLayout());
        regFrame.getContentPane().setBackground(Color.white);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        String[] labels = {
                "Name", "Username", "Contact", "Email", "Password",
                "License Number", "Specialization", "Experience (years)",
                "Available Timings", "Gender", "PDF Path"
        };

        JTextField nameField = new JTextField();
        JTextField usernameField = new JTextField();
        JTextField contactField = new JTextField();
        JTextField emailField = new JTextField();
        JPasswordField passwordField = new JPasswordField();
        JTextField licenseField = new JTextField();
        JTextField specializationField = new JTextField();
        JTextField experienceField = new JTextField();
        JTextField timingField = new JTextField();

        JRadioButton maleBtn = new JRadioButton("Male");
        JRadioButton femaleBtn = new JRadioButton("Female");
        JRadioButton otherBtn = new JRadioButton("Other");
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(maleBtn);
        genderGroup.add(femaleBtn);
        genderGroup.add(otherBtn);
        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        genderPanel.setBackground(Color.white);
        genderPanel.add(maleBtn);
        genderPanel.add(femaleBtn);
        genderPanel.add(otherBtn);

        JTextField pdfField = new JTextField();
        pdfField.setEditable(false);
        JButton browseBtn = new JButton("Browse...");
        stylePrimaryButton(browseBtn);
        JPanel pdfPanel = new JPanel(new BorderLayout());
        pdfPanel.add(pdfField, BorderLayout.CENTER);
        pdfPanel.add(browseBtn, BorderLayout.EAST);

        browseBtn.addActionListener(e -> {
            JFileChooser fileChooser = new JFileChooser();
            int result = fileChooser.showOpenDialog(regFrame);
            if (result == JFileChooser.APPROVE_OPTION) {
                pdfField.setText(fileChooser.getSelectedFile().getAbsolutePath());
            }
        });

        JComponent[] fields = {
                nameField, usernameField, contactField, emailField,
                passwordField, licenseField, specializationField,
                experienceField, timingField, genderPanel, pdfPanel
        };

        for (int i = 0; i < labels.length; i++) {
            gbc.gridx = 0;
            gbc.gridy = i;
            regFrame.add(new JLabel(labels[i] + ":"), gbc);
            gbc.gridx = 1;
            regFrame.add(fields[i], gbc);
        }

        JButton submitBtn = new JButton("Submit");
        styleSubmitButton(submitBtn);
        gbc.gridx = 1;
        gbc.gridy = labels.length;
        regFrame.add(submitBtn, gbc);

        submitBtn.addActionListener(ae -> {
            String name = nameField.getText().trim();
            String username = usernameField.getText().trim();
            String contact = contactField.getText().trim();
            String email = emailField.getText().trim();
            String password = new String(passwordField.getPassword());
            String license = licenseField.getText().trim();
            String specialization = specializationField.getText().trim();
            String experience = experienceField.getText().trim();
            String timings = timingField.getText().trim();
            String pdfPath = pdfField.getText().trim();
            String gender = maleBtn.isSelected() ? "Male" : femaleBtn.isSelected() ? "Female" : otherBtn.isSelected() ? "Other" : "";

            if (name.isEmpty()) {
                showMessage("Name cannot be empty or invalid."); return;
            }
            if (!isValidName(name)) {
                showMessage("Enter a valid name."); return;
            }
            if (username.isEmpty()) {
                showMessage("Username cannot be empty."); return;
            }
            if (contact.isEmpty() || !isValidContact(contact)) {
                showMessage("Enter a valid 10-digit contact number."); return;
            }
            if (email.isEmpty() || !isValidEmail(email)) {
                showMessage("Enter a valid email address."); return;
            }
            if (password.isEmpty()) {
                showMessage("Password cannot be empty."); return;
            }
            if (license.isEmpty()) {
                showMessage("License number cannot be empty."); return;
            }
            if (specialization.isEmpty()) {
                showMessage("Specialization cannot be empty."); return;
            }
            if (experience.isEmpty() || !isValidExperience(experience)) {
                showMessage("Enter valid experience in years (1-99)."); return;
            }
            if (timings.isEmpty() || !isValidTimings(timings)) {
                showMessage("Enter valid available timings format (e.g., 9AM-5PM)."); return;
            }
            if (gender.isEmpty()) {
                showMessage("Please select a gender."); return;
            }
            if (pdfPath.isEmpty()) {
                showMessage("Please select a certificate PDF."); return;
            }

            try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/e-health-care", "root", "")) {
                String checkQuery = "SELECT * FROM doctor_registration WHERE username = ? OR email = ?";
                PreparedStatement checkStmt = con.prepareStatement(checkQuery);
                checkStmt.setString(1, username);
                checkStmt.setString(2, email);
                ResultSet rs = checkStmt.executeQuery();

                if (rs.next()) {
                    showMessage("Username or Email already exists.");
                    return;
                }

                String query = "INSERT INTO doctor_registration (name, username, contact, email, password, license_number, specialization, experience, available_timings, gender, pdf_path, status) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, 'pending')";
                PreparedStatement ps = con.prepareStatement(query);
                ps.setString(1, name);
                ps.setString(2, username);
                ps.setString(3, contact);
                ps.setString(4, email);
                ps.setString(5, password);
                ps.setString(6, license);
                ps.setString(7, specialization);
                ps.setString(8, experience);
                ps.setString(9, timings);
                ps.setString(10, gender);
                ps.setString(11, pdfPath);
                ps.executeUpdate();

                showMessage("Registration successful! Await admin approval.");
                regFrame.dispose();
            } catch (SQLException e) {
                e.printStackTrace();
                showMessage("Error: " + e.getMessage());
            }
        });

        regFrame.setVisible(true);
    }
    private void showLoginForm() {
        JFrame loginFrame = new JFrame("Doctor Login");
        loginFrame.setSize(400, 350);
        loginFrame.setLocationRelativeTo(null);
        loginFrame.setLayout(new GridBagLayout());
        loginFrame.getContentPane().setBackground(Color.white);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel header = new JLabel("Doctor Login", SwingConstants.CENTER);
        header.setFont(new Font("Segoe UI", Font.BOLD, 20));
        header.setForeground(new Color(0, 102, 204));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        loginFrame.add(header, gbc);
        gbc.gridwidth = 1;

        JTextField usernameField = new JTextField();
        JTextField emailField = new JTextField();
        JPasswordField passwordField = new JPasswordField();
        JTextField licenseField = new JTextField();

        JButton loginSubmitBtn = new JButton("Login");
        styleButton(loginSubmitBtn);

        String[] labels = {"Username", "Email", "Password", "License Number"};
        JComponent[] fields = {usernameField, emailField, passwordField, licenseField};

        for (int i = 0; i < labels.length; i++) {
            gbc.gridx = 0;
            gbc.gridy = i + 1;
            loginFrame.add(new JLabel(labels[i] + ":"), gbc);
            gbc.gridx = 1;
            loginFrame.add(fields[i], gbc);
        }

        gbc.gridx = 1;
        gbc.gridy = 5;
        loginFrame.add(loginSubmitBtn, gbc);

        loginSubmitBtn.addActionListener(ae -> {
            String username = usernameField.getText().trim();
            String email = emailField.getText().trim();
            String password = new String(passwordField.getPassword());
            String license = licenseField.getText().trim();

            if (username.isEmpty() || email.isEmpty() || password.isEmpty() || license.isEmpty()) {
                showMessage("Please fill all fields.");
                return;
            }

            try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/e-health-care", "root", "")) {
                String query = "SELECT * FROM doctor_registration WHERE username=? AND email=? AND password=? AND license_number=?";
                PreparedStatement ps = con.prepareStatement(query);
                ps.setString(1, username);
                ps.setString(2, email);
                ps.setString(3, password);
                ps.setString(4, license);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    String status = rs.getString("status");
                    String doctorName = rs.getString("name");

                    if ("approved".equalsIgnoreCase(status)) {
                        JOptionPane.showMessageDialog(loginFrame, "Welcome Dr. " + doctorName);
                        loginFrame.dispose();
                        new DoctorDashboard(email); // Assuming this exists
                    } else {
                        showMessage("Your registration is pending approval.");
                    }
                } else {
                    showMessage("Invalid login credentials.");
                }
            } catch (SQLException e) {
                e.printStackTrace();
                showMessage("Login failed: " + e.getMessage());
            }
        });

        loginFrame.setVisible(true);
    }

    private void showMessage(String msg) {
        JOptionPane.showMessageDialog(this, msg);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(DoctorRegistration::new);
    }
}