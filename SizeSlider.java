package camel;

/**
 * Authors: Lab 3
 * Date: 2024
 * Purpose: A labelled slider GUI element for controlling camel size (50-150%).
 * Public methods:
 *   - getLabel(): returns the JLabel
 *   - getSlider(): returns the JSlider
 */

import javax.swing.JLabel;
import javax.swing.JSlider;

public class SizeSlider {

    private JLabel label;
    private JSlider slider;

    public SizeSlider() {
        label = new JLabel("Camel Size:");
        slider = new JSlider(JSlider.HORIZONTAL, 50, 150, 100);
        slider.setMajorTickSpacing(25);
        slider.setPaintTicks(true);
        slider.setPaintLabels(true);
    }

    public JLabel getLabel() {
        return label;
    }

    public JSlider getSlider() {
        return slider;
    }
}
