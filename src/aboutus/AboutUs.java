package aboutus;

import javax.swing.*;
import java.awt.*;

public class AboutUs extends JFrame {

    public AboutUs() {
        setTitle("About Us - E-Health Care System");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Colors
        Color red = new Color(200, 0, 0);
        Color blue = new Color(0, 102, 204);
        Color purple = new Color(128, 0, 128);

        // Fonts
        Font titleFont = new Font("SansSerif", Font.BOLD, 36);
        Font headingFont = new Font("SansSerif", Font.BOLD, 24);
        Font bodyFont = new Font("SansSerif", Font.PLAIN, 18);

        // Main Panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));

        // Title
        JLabel title = new JLabel("About Us");
        title.setFont(titleFont);
        title.setForeground(red);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Website Name
        JLabel websiteName = new JLabel("Welcome to E-Health Care System");
        websiteName.setFont(headingFont);
        websiteName.setForeground(blue);
        websiteName.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Welcome Text
        JTextArea welcomeText = createTextArea(
                "At E-Health Care System, we bridge the gap between patients and qualified doctors " +
                        "through a secure, digital healthcare platform.\n\n" +
                        "Our system is designed to make appointments, access medical history, and receive treatment " +
                        "easier, faster, and more efficient.",
                bodyFont
        );

        // Section: What We Offer
        JLabel offerHeader = createSectionHeader("What We Offer", purple, headingFont);
        JTextArea offerText = createTextArea(
                "• For Patients: Book appointments, submit medical history, and connect with doctors.\n" +
                        "• For Doctors: Manage patients, view requests, and provide better care.\n" +
                        "• For Admins: Approve doctors, manage users, and monitor the system.",
                bodyFont
        );

        // Section: Why Choose Us
        JLabel chooseHeader = createSectionHeader("Why Choose Us", purple, headingFont);
        JTextArea chooseText = createTextArea(
                "We offer a user-friendly platform focused on privacy and performance.\n" +
                        "Experience seamless coordination between patients, doctors, and admins.",
                bodyFont
        );

        // Section: Join Us Today
        JLabel joinHeader = createSectionHeader("Join Us Today", purple, headingFont);
        JTextArea joinText = createTextArea(
                "Whether you're a patient, doctor, or admin, we welcome you to the E-Health Care System.\n" +
                        "Let’s transform healthcare together!",
                bodyFont
        );

        // Add components to main panel
        mainPanel.add(title);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        mainPanel.add(websiteName);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        mainPanel.add(welcomeText);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 25)));
        mainPanel.add(offerHeader);
        mainPanel.add(offerText);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 25)));
        mainPanel.add(chooseHeader);
        mainPanel.add(chooseText);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 25)));
        mainPanel.add(joinHeader);
        mainPanel.add(joinText);

        JScrollPane scrollPane = new JScrollPane(mainPanel);
        scrollPane.setBorder(null);
        add(scrollPane);
    }

    private JTextArea createTextArea(String content, Font font) {
        JTextArea textArea = new JTextArea(content);
        textArea.setFont(font);
        textArea.setWrapStyleWord(true);
        textArea.setLineWrap(true);
        textArea.setEditable(false);
        textArea.setOpaque(false);
        textArea.setAlignmentX(Component.CENTER_ALIGNMENT);
        textArea.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        return textArea;
    }

    private JLabel createSectionHeader(String text, Color color, Font font) {
        JLabel label = new JLabel(text);
        label.setFont(font);
        label.setForeground(color);
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        return label;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AboutUs().setVisible(true));
    }
}
