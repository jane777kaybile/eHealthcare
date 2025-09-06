package emailSender;

import javax.mail.Authenticator;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import java.util.Properties;

public class EmailSender {
    public static void sendApprovalEmail(String toEmail, String doctorName, int doctorId, String username, String password) {
        final String fromEmail = "your-email@gmail.com"; // replace with sender's email
        final String appPassword = "your-app-password"; // replace with generated app password

        // Set email server properties
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        // Create session with authentication
        Session session = Session.getInstance(props, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(fromEmail, appPassword);
            }
        });

        try {
            // Compose the message
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(fromEmail));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(toEmail));
            message.setSubject("Doctor Approval Confirmation");

            String emailBody = String.format(
                    "Dear Dr. %s,\n\n" +
                            "Congratulations! Your registration has been approved by the Admin.\n\n" +
                            "Here are your login credentials:\n" +
                            "Doctor ID: %d\n" +
                            "Username: %s\n" +
                            "Password: %s\n\n" +
                            "You may now access the system using your credentials.\n\n" +
                            "Regards,\nE-Health Care Team",
                    doctorName, doctorId, username, password
            );

            message.setText(emailBody);

            // Send the message
            Transport.send(message);
            System.out.println("Approval email sent successfully to " + toEmail);

        } catch (MessagingException e) {
            System.err.println("Failed to send approval email: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
