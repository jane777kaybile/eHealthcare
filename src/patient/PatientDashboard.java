package patient;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.util.*;
import java.util.Date;
import java.util.List;

public class PatientDashboard extends JFrame {

    private final Map<String, List<Doctor>> doctorsByCategory = new HashMap<>();
    private String patientName;

    public PatientDashboard(String patientName) {
        this.patientName = patientName;

        setTitle("Patient Dashboard");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Fetch Doctors
        fetchDoctorData();

        // Category Buttons
        JPanel categoryPanel = new JPanel(new GridLayout(3, 3, 15, 15));
        categoryPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 30, 30));
        String[] categories = {
                "Eye Specialist", "Ear Specialist", "Dermatologist",
                "Cardiologist", "Hair Specialist", "Cold & Flu",
                "Pediatrician (Baby Doctor)", "Dentist", "Others"
        };
        for (String category : categories) {
            JButton button = new JButton(category);
            button.setFont(new Font("Arial", Font.PLAIN, 14));
            button.addActionListener(e -> showDoctorsInCategory(category));
            categoryPanel.add(button);
        }
        add(categoryPanel, BorderLayout.CENTER);

        // Bottom panel for View Prescriptions button
        JPanel bottomPanel = new JPanel();
        JButton viewPrescriptionsButton = createStyledButton("View Prescriptions");
        viewPrescriptionsButton.addActionListener(e -> showPrescriptions());
        bottomPanel.add(viewPrescriptionsButton);
        add(bottomPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setFocusPainted(false);
        button.setFont(new Font("Arial", Font.PLAIN, 13));
        button.setBackground(new Color(100, 149, 237));
        button.setForeground(Color.WHITE);
        button.setPreferredSize(new Dimension(150, 30));
        return button;
    }

    private void fetchDoctorData() {
        try {
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/e-health-care", "root", "");
            PreparedStatement ps = con.prepareStatement("SELECT name, specialization, available_timings, email FROM doctor_registration");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Doctor doctor = new Doctor(
                        rs.getString("name"),
                        rs.getString("specialization").toLowerCase(),
                        rs.getString("available_timings"),
                        rs.getString("email")
                );
                String category = mapSpecializationToCategory(doctor.specialization);
                doctorsByCategory.computeIfAbsent(category, k -> new ArrayList<>()).add(doctor);
            }

            rs.close();
            ps.close();
            con.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error fetching doctor data: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private String mapSpecializationToCategory(String specialization) {
        specialization = specialization.toLowerCase();
        if (specialization.contains("eye")) return "Eye Specialist";
        else if (specialization.contains("ear")) return "Ear Specialist";
        else if (specialization.contains("derma")) return "Dermatologist";
        else if (specialization.contains("cardio")) return "Cardiologist";
        else if (specialization.contains("hair")) return "Hair Specialist";
        else if (specialization.contains("cold") || specialization.contains("flu")) return "Cold & Flu";
        else if (specialization.contains("child") || specialization.contains("pediatric")) return "Pediatrician (Baby Doctor)";
        else if (specialization.contains("dent")) return "Dentist";
        else return "Others";
    }

    private void showDoctorsInCategory(String category) {
        List<Doctor> doctors = doctorsByCategory.getOrDefault(category, new ArrayList<>());
        if (doctors.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No doctors available in " + category, "No Doctors Found", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        JPanel panel = new JPanel(new GridLayout(0, 1, 10, 10));
        panel.setPreferredSize(new Dimension(400, 300));
        for (Doctor doc : doctors) {
            JButton doctorButton = new JButton("<html><b>" + doc.name + "</b><br/>Available: " + doc.availableTimings + "<br/>Email: " + doc.email + "</html>");
            doctorButton.setFont(new Font("Arial", Font.PLAIN, 12));
            doctorButton.addActionListener(e -> fillMedicalFormsThenSendAppointment(doc));
            panel.add(doctorButton);
        }

        JScrollPane scrollPane = new JScrollPane(panel);
        JOptionPane.showMessageDialog(this, scrollPane, "Doctors in " + category, JOptionPane.PLAIN_MESSAGE);
    }

    private void fillMedicalFormsThenSendAppointment(Doctor doctor) {
        // === Medical History Panel ===
        JPanel medicalFormPanel = new JPanel();
        medicalFormPanel.setLayout(new BoxLayout(medicalFormPanel, BoxLayout.Y_AXIS));

        // Personal Info
        JTextField dob = new JTextField(15);
        JTextField gender = new JTextField(15);
        JTextField contactInfo = new JTextField(15);
        JPanel personalPanel = new JPanel(new GridLayout(3, 2, 5, 5));
        personalPanel.setBorder(BorderFactory.createTitledBorder("Personal Info"));
        personalPanel.add(new JLabel("Date of Birth:")); personalPanel.add(dob);
        personalPanel.add(new JLabel("Gender:")); personalPanel.add(gender);
        personalPanel.add(new JLabel("Contact Info:")); personalPanel.add(contactInfo);
        medicalFormPanel.add(personalPanel);

        // Medical Background
        JTextField conditions = new JTextField(15);
        JTextField surgeries = new JTextField(15);
        JTextField allergies = new JTextField(15);
        JTextField medications = new JTextField(15);
        JPanel medicalBackgroundPanel = new JPanel(new GridLayout(4, 2, 5, 5));
        medicalBackgroundPanel.setBorder(BorderFactory.createTitledBorder("Medical Background"));
        medicalBackgroundPanel.add(new JLabel("Past Conditions:")); medicalBackgroundPanel.add(conditions);
        medicalBackgroundPanel.add(new JLabel("Surgeries/Hospitalizations:")); medicalBackgroundPanel.add(surgeries);
        medicalBackgroundPanel.add(new JLabel("Allergies:")); medicalBackgroundPanel.add(allergies);
        medicalBackgroundPanel.add(new JLabel("Current Medications:")); medicalBackgroundPanel.add(medications);
        medicalFormPanel.add(medicalBackgroundPanel);

        // Lifestyle
        JTextField smoking = new JTextField(15);
        JTextField alcohol = new JTextField(15);
        JTextField exercise = new JTextField(15);
        JTextField familyHistory = new JTextField(15);
        JPanel lifestylePanel = new JPanel(new GridLayout(4, 2, 5, 5));
        lifestylePanel.setBorder(BorderFactory.createTitledBorder("Lifestyle"));
        lifestylePanel.add(new JLabel("Smoking Status:")); lifestylePanel.add(smoking);
        lifestylePanel.add(new JLabel("Alcohol Use:")); lifestylePanel.add(alcohol);
        lifestylePanel.add(new JLabel("Exercise Habits:")); lifestylePanel.add(exercise);
        lifestylePanel.add(new JLabel("Family History:")); lifestylePanel.add(familyHistory);
        medicalFormPanel.add(lifestylePanel);

        int histResult = JOptionPane.showConfirmDialog(this, medicalFormPanel, "Medical History", JOptionPane.OK_CANCEL_OPTION);
        if (histResult != JOptionPane.OK_OPTION) return;

        // === Current Symptoms Panel ===
        JPanel symptomsPanel = new JPanel(new GridLayout(4, 2, 5, 5));
        JTextField age = new JTextField();
        JTextField email = new JTextField();
        JTextField problem = new JTextField();
        JTextArea symptomsArea = new JTextArea(3, 20);
        JScrollPane scrollSymptoms = new JScrollPane(symptomsArea);

        symptomsPanel.setBorder(BorderFactory.createTitledBorder("Current Symptoms"));
        symptomsPanel.add(new JLabel("Age:")); symptomsPanel.add(age);
        symptomsPanel.add(new JLabel("Email:")); symptomsPanel.add(email);
        symptomsPanel.add(new JLabel("Main Problem:")); symptomsPanel.add(problem);
        symptomsPanel.add(new JLabel("Symptoms Description:")); symptomsPanel.add(scrollSymptoms);

        int symResult = JOptionPane.showConfirmDialog(this, symptomsPanel, "Current Symptoms", JOptionPane.OK_CANCEL_OPTION);
        if (symResult != JOptionPane.OK_OPTION) return;

        saveMedicalDataToDatabase(patientName, dob.getText(), gender.getText(), contactInfo.getText(),
                conditions.getText(), surgeries.getText(), allergies.getText(), medications.getText(),
                smoking.getText(), alcohol.getText(), exercise.getText(), familyHistory.getText(),
                Integer.parseInt(age.getText()), email.getText(), problem.getText(), symptomsArea.getText());

        sendAppointmentRequest(doctor);
    }

    private void saveMedicalDataToDatabase(String name, String dob, String gender, String contactInfo,
                                           String conditions, String surgeries, String allergies, String medications,
                                           String smoking, String alcohol, String exercise, String familyHistory,
                                           int age, String email, String problem, String symptoms) {
        try {
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/e-health-care", "root", "");

            String insertHistory = "INSERT INTO medical_history (patient_name, dob, gender, contact_info, past_conditions, surgeries, allergies, medications, smoking, alcohol, exercise, family_history) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement ps1 = con.prepareStatement(insertHistory);
            ps1.setString(1, name);
            ps1.setString(2, dob);
            ps1.setString(3, gender);
            ps1.setString(4, contactInfo);
            ps1.setString(5, conditions);
            ps1.setString(6, surgeries);
            ps1.setString(7, allergies);
            ps1.setString(8, medications);
            ps1.setString(9, smoking);
            ps1.setString(10, alcohol);
            ps1.setString(11, exercise);
            ps1.setString(12, familyHistory);
            ps1.executeUpdate();
            ps1.close();

            String insertSymptoms = "INSERT INTO current_symptoms (patient_name, age, email, problem, symptoms) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps2 = con.prepareStatement(insertSymptoms);
            ps2.setString(1, name);
            ps2.setInt(2, age);
            ps2.setString(3, email);
            ps2.setString(4, problem);
            ps2.setString(5, symptoms);
            ps2.executeUpdate();
            ps2.close();

            con.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error saving medical data: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void sendAppointmentRequest(Doctor doctor) {
        JTextField appointmentDetailsField = new JTextField();
        appointmentDetailsField.setPreferredSize(new Dimension(200, 30));
        int result = JOptionPane.showConfirmDialog(this, appointmentDetailsField,
                "Enter your name for appointment from Dr. " + doctor.name, JOptionPane.OK_CANCEL_OPTION);

        if (result == JOptionPane.OK_OPTION) {
            String details = appointmentDetailsField.getText();
            if (!details.isEmpty()) {
                saveAppointmentToDatabase(doctor, details);
            } else {
                JOptionPane.showMessageDialog(this, "Appointment details cannot be empty.");
            }
        }
    }

    private void saveAppointmentToDatabase(Doctor doctor, String details) {
        try {
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/e-health-care", "root", "");
            String insert = "INSERT INTO appointments (patient_name, doctor_name, doctor_email, details) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(insert);
            ps.setString(1, patientName);
            ps.setString(2, doctor.name);
            ps.setString(3, doctor.email);
            ps.setString(4, details);
            ps.executeUpdate();
            ps.close();
            con.close();
            JOptionPane.showMessageDialog(this, "Appointment request sent to Dr. " + doctor.name);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error saving appointment: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // === New method to view prescriptions ===
    private void showPrescriptions() {
        try {
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/e-health-care", "root", "");
            String query = "SELECT doctor_email, prescription_text, created_at FROM prescriptions WHERE patient_name = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, patientName);
            ResultSet rs = ps.executeQuery();

            StringBuilder prescriptionsText = new StringBuilder();
            while (rs.next()) {
                String doctor = rs.getString("doctor_email");
                String details = rs.getString("prescription_text");
                Date date = rs.getDate("created_at");
                prescriptionsText.append("Doctor: ").append(doctor)
                        .append("\nDate: ").append(date)
                        .append("\nPrescription:\n").append(details)
                        .append("\n\n----------------------\n\n");
            }

            rs.close();
            ps.close();
            con.close();

            if (prescriptionsText.length() == 0) {
                JOptionPane.showMessageDialog(this, "No prescriptions found for you.", "Prescriptions", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JTextArea textArea = new JTextArea(prescriptionsText.toString());
                textArea.setEditable(false);
                JScrollPane scrollPane = new JScrollPane(textArea);
                scrollPane.setPreferredSize(new Dimension(500, 400));
                JOptionPane.showMessageDialog(this, scrollPane, "Your Prescriptions", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error fetching prescriptions: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Helper Doctor class
    private static class Doctor {
        String name;
        String specialization;
        String availableTimings;
        String email;

        public Doctor(String name, String specialization, String availableTimings, String email) {
            this.name = name;
            this.specialization = specialization;
            this.availableTimings = availableTimings;
            this.email = email;
        }
    }

    // For testing - you can remove this main method later
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PatientDashboard("John Doe"));
    }
}
