package contact;

import home.HomePage; // Import the Homepage class from the home package

import javax.swing.*;
import java.awt.*;

public class ContactUs extends JFrame {
    public ContactUs() {
        setTitle("Contact Us");
        setSize(550, 500);
        setLocationRelativeTo(null); // Center the frame
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Close only this window

        // Main panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBackground(new Color(255, 255, 255));

        // Header panel with background color
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(0, 102, 204));
        JLabel titleLabel = new JLabel("📞 Contact Us");
        titleLabel.setFont(new Font("Verdana", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel);
        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // Center panel for content
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(Color.WHITE);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        contentPanel.add(createStyledLabel("📱 Phone: 9815125310", new Color(255, 51, 51)));
        contentPanel.add(createStyledLabel("✉️ Email: kabitabicte777@gmail.com", new Color(255, 153, 0)));
        contentPanel.add(createStyledLabel("📍 Address: Bhadgau (High School Tar-01), Nepal", new Color(102, 0, 204)));

        contentPanel.add(Box.createRigidArea(new Dimension(0, 15)));

        contentPanel.add(createStyledLabel("🕒 Office Hours: Sunday - Friday, 9 AM to 5 PM", new Color(0, 153, 76)));
        contentPanel.add(createStyledLabel("🌐 Website: www.ehcs-nepal.org", new Color(255, 102, 0)));
        contentPanel.add(createStyledLabel("💬 24/7 Helpdesk for emergency support", new Color(51, 102, 255)));
        contentPanel.add(createStyledLabel("👨‍⚕️ Connect with verified doctors through our platform", new Color(204, 0, 102)));

        contentPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        // Back button with color
        JButton backButton = new JButton("← Back");
        backButton.setFocusPainted(false);
        backButton.setBackground(new Color(255, 204, 0));
        backButton.setForeground(Color.BLACK);
        backButton.setFont(new Font("Arial", Font.BOLD, 16));
        backButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        backButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        backButton.addActionListener(e -> {
            dispose(); // Close current window
            new HomePage(); // Open Homepage
        });

        contentPanel.add(backButton);

        mainPanel.add(contentPanel, BorderLayout.CENTER);

        add(mainPanel);
        setVisible(true);
    }

    private JLabel createStyledLabel(String text, Color color) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 17));
        label.setForeground(color);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        label.setBorder(BorderFactory.createEmptyBorder(5, 0, 5, 0));
        return label;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ContactUs::new);
    }
}
