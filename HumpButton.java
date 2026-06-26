package camel;

/**
 * Authors: Lab 3
 * Date: 2024
 * Purpose: A labelled button GUI element for toggling between RoundedHump and FlatHump.
 * Public methods:
 *   - getLabel(): returns the JLabel
 *   - getButton(): returns the JButton
 */

import javax.swing.JButton;
import javax.swing.JLabel;

public class HumpButton {

    private JLabel label;
    private JButton button;

    public HumpButton() {
        label = new JLabel("Hump Style:");
        button = new JButton("Toggle Hump Shape");
    }

    public JLabel getLabel() {
        return label;
    }

    public JButton getButton() {
        return button;
    }
}
