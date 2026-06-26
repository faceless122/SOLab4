package camel;

/**
 * Authors: Lab 3
 * Date: 2024
 * Purpose: A labelled button GUI element for cycling through camel colours.
 * Public methods:
 *   - getLabel(): returns the JLabel
 *   - getButton(): returns the JButton
 */

import javax.swing.JButton;
import javax.swing.JLabel;

public class ColorButton {

    private JLabel label;
    private JButton button;

    public ColorButton() {
        label = new JLabel("Camel Colour:");
        button = new JButton("Next Colour");
    }

    public JLabel getLabel() {
        return label;
    }

    public JButton getButton() {
        return button;
    }
}
