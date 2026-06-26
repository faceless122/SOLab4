package camel;

/**
 * Authors: Lab 3
 * Date: 2024
 * Purpose: A labelled button GUI element for toggling between day and night scene.
 * Public methods:
 *   - getLabel(): returns the JLabel
 *   - getButton(): returns the JButton
 */

import javax.swing.JButton;
import javax.swing.JLabel;

public class DayNightButton {

    private JLabel label;
    private JButton button;

    public DayNightButton() {
        label = new JLabel("Day/Night:");
        button = new JButton("Toggle Day/Night");
    }

    public JLabel getLabel() {
        return label;
    }

    public JButton getButton() {
        return button;
    }
}
