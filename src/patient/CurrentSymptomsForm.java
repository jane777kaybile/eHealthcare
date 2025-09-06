package patient;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class CurrentSymptomsForm {

    public Map<String, String> showForm(Component parentComponent) {
        JTextField age = new JTextField();
        JTextField contact = new JTextField();
        JTextField email = new JTextField();
        JTextField problem = new JTextField();
        JTextArea symptoms = new JTextArea(3, 20);

        JPanel panel = new JPanel(new GridLayout(6, 2));
        panel.add(new JLabel("Age:")); panel.add(age);
        panel.add(new JLabel("Contact Info:")); panel.add(contact);
        panel.add(new JLabel("Email:")); panel.add(email);
        panel.add(new JLabel("Problem:")); panel.add(problem);
        panel.add(new JLabel("Symptoms:")); panel.add(new JScrollPane(symptoms));

        int result = JOptionPane.showConfirmDialog(parentComponent, panel, "Current Symptoms", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            Map<String, String> data = new HashMap<>();
            data.put("age", age.getText());
            data.put("contact", contact.getText());
            data.put("email", email.getText());
            data.put("problem", problem.getText());
            data.put("symptoms", symptoms.getText());
            return data;
        }

        return null;
    }
}
