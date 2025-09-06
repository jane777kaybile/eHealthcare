package utils;

import javax.swing.*;
import java.awt.*;

public class CustomStyle {
    public static void styleButton(JButton button) {
        button.setFont(new Font("Arial", Font.PLAIN, 14));
        button.setBackground(new Color(0x90CAF9));
        button.setFocusPainted(false);
    }
}
