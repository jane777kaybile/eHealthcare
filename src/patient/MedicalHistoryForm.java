package patient;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class MedicalHistoryForm {

    public Map<String, String> showForm(Component parentComponent) {
        JTextField allergies = new JTextField();
        JTextField medicines = new JTextField();
        JTextField sideEffects = new JTextField();
        JTextField diseases = new JTextField();
        JTextField dose = new JTextField();

        JPanel panel = new JPanel(new GridLayout(6, 2));
        panel.add(new JLabel("Past Allergies:")); panel.add(allergies);
        panel.add(new JLabel("Past Medicines:")); panel.add(medicines);
        panel.add(new JLabel("Side Effects:")); panel.add(sideEffects);
        panel.add(new JLabel("Other Diseases:")); panel.add(diseases);
        panel.add(new JLabel("Medicine Dose Used:")); panel.add(dose);

        int result = JOptionPane.showConfirmDialog(parentComponent, panel, "Medical History", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            Map<String, String> data = new HashMap<>();
            data.put("allergies", allergies.getText());
            data.put("medicines", medicines.getText());
            data.put("sideEffects", sideEffects.getText());
            data.put("diseases", diseases.getText());
            data.put("dose", dose.getText());
            return data;
        }

        return null;
    }
}
