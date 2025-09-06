package home;

import admin.AdminLogin;
import doctor.DoctorRegistration;
import patient.PatientRegistration;
import aboutus.AboutUs;
import contact.ContactUs;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;

public class HomePage extends JFrame {

    public HomePage() {
        setTitle("E-HealthCare System");
        setExtendedState(JFrame.MAXIMIZED_BOTH); // Fullscreen
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // === Main Panel ===
        Color skyBlue = new Color(135, 206, 235);
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(skyBlue);

        // === Center Content Panel ===
        JPanel centerPanel = new JPanel();
        centerPanel.setBackground(skyBlue);
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));

        // Custom welcome label with yellow text and black stroke border
        StrokedLabel welcomeLabel = new StrokedLabel("Welcome to E-HealthCare System", JLabel.CENTER, Color.BLACK, 2f);
        welcomeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        welcomeLabel.setPreferredSize(new Dimension(900, 120));  // Added preferred size to avoid clipping
        welcomeLabel.setMaximumSize(new Dimension(Short.MAX_VALUE, 120)); // Let width expand, fixed height

        JButton exploreButton = new JButton("Explore Our Services");
        exploreButton.setFocusPainted(false);
        exploreButton.setFont(new Font("Tahoma", Font.BOLD, 18));
        exploreButton.setBackground(new Color(220, 20, 60)); // Crimson Red
        exploreButton.setForeground(Color.WHITE);
        exploreButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        exploreButton.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 2, true));
        exploreButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Extra descriptive lines
        JLabel line1 = new JLabel("Access doctors, book appointments, and manage your health effortlessly.");
        line1.setFont(new Font("SansSerif", Font.PLAIN, 16));
        line1.setForeground(new Color(60, 63, 65));
        line1.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel line2 = new JLabel("Safe, secure, and available anytime, anywhere.");
        line2.setFont(new Font("SansSerif", Font.PLAIN, 16));
        line2.setForeground(new Color(60, 63, 65));
        line2.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel tagline = new JLabel("Your health, our priority — Fast. Reliable. Trusted.");
        tagline.setFont(new Font("SansSerif", Font.ITALIC, 18));
        tagline.setForeground(new Color(60, 63, 65));
        tagline.setAlignmentX(Component.CENTER_ALIGNMENT);
        tagline.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));

        // Push welcome label lower with more vertical space
        centerPanel.add(Box.createVerticalStrut(100)); // reduced from 150 for better overall spacing
        centerPanel.add(welcomeLabel);
        centerPanel.add(Box.createVerticalStrut(40));
        centerPanel.add(exploreButton);
        centerPanel.add(Box.createVerticalStrut(15));
        centerPanel.add(line1);
        centerPanel.add(line2);
        centerPanel.add(Box.createVerticalStrut(30));
        centerPanel.add(tagline);
        centerPanel.add(Box.createVerticalGlue());

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        // === Navbar at Top-Right, Horizontal Layout with Dark Blue Buttons ===
        JPanel navbarPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 20));
        navbarPanel.setBackground(skyBlue);

        JButton homeButton = createStyledButton("Home");
        JButton adminButton = createStyledButton("Admin");
        JButton doctorButton = createStyledButton("Doctor");
        JButton patientButton = createStyledButton("Patient");
        JButton aboutUsButton = createStyledButton("About Us");
        JButton contactUsButton = createStyledButton("Contact Us");

        navbarPanel.add(homeButton);
        navbarPanel.add(adminButton);
        navbarPanel.add(doctorButton);
        navbarPanel.add(patientButton);
        navbarPanel.add(aboutUsButton);
        navbarPanel.add(contactUsButton);

        // Add navbarPanel to top of the frame
        add(navbarPanel, BorderLayout.NORTH);
        add(mainPanel, BorderLayout.CENTER);

        // Button Actions
        homeButton.addActionListener(e -> JOptionPane.showMessageDialog(null, "You are on Home Page."));
        adminButton.addActionListener(e -> {
            new AdminLogin().setVisible(true);
            dispose();
        });
        doctorButton.addActionListener(e -> {
            new DoctorRegistration().setVisible(true);
            dispose();
        });
        patientButton.addActionListener(e -> {
            new PatientRegistration().setVisible(true);
            dispose();
        });
        aboutUsButton.addActionListener(e -> {
            new AboutUs().setVisible(true);
            dispose();
        });
        contactUsButton.addActionListener(e -> {
            new ContactUs().setVisible(true);
            dispose();
        });

        setVisible(true);
    }

    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setFocusPainted(false);
        button.setFont(new Font("Tahoma", Font.BOLD, 16)); // Slightly bigger font
        // Dark Blue color
        Color darkBlue = new Color(0, 51, 102);
        button.setBackground(darkBlue);
        button.setForeground(Color.WHITE);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createLineBorder(new Color(0, 35, 70))); // Darker blue border

        // Set preferred size for wider buttons
        button.setPreferredSize(new Dimension(140, 40)); // width=140, height=40

        return button;
    }

    // Custom JLabel subclass to draw text with stroke (border)
    static class StrokedLabel extends JLabel {
        private final Color strokeColor;
        private final float strokeWidth;

        public StrokedLabel(String text, int alignment, Color strokeColor, float strokeWidth) {
            super(text, alignment);
            this.strokeColor = strokeColor;
            this.strokeWidth = strokeWidth;
            setFont(new Font("Serif", Font.BOLD, 44)); // Bigger font size
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

            String text = getText();
            Font font = getFont();

            // Draw outline using TextLayout
            java.awt.font.TextLayout tl = new java.awt.font.TextLayout(text, font, g2.getFontRenderContext());
            Shape shape = tl.getOutline(null);

            // Center the text horizontally and vertically
            Rectangle2D bounds = shape.getBounds2D();
            double textWidth = bounds.getWidth();
            double textHeight = bounds.getHeight();
            double xOffset = (getWidth() - textWidth) / 2 - bounds.getX();
            double yOffset = (getHeight() + textHeight) / 2 - bounds.getY();

            AffineTransform transform = AffineTransform.getTranslateInstance(xOffset, yOffset);
            Shape translatedShape = transform.createTransformedShape(shape);

            // Draw the stroke (border)
            g2.setStroke(new BasicStroke(strokeWidth));
            g2.setColor(strokeColor);
            g2.draw(translatedShape);

            // Fill the text
            g2.setColor(Color.YELLOW);
            g2.fill(translatedShape);

            g2.dispose();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(HomePage::new);
    }
}
