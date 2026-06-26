package camel;

/**
 * Authors: Lab 3
 * Date: 2024
 * Purpose: A rounded (oval) hump variant for a camel. Extends Hump.
 * Public methods:
 *   - draw(): draws the hump as a filled oval
 */

import java.awt.Color;

public class RoundedHump extends Hump {

    public RoundedHump(int x, int y, int width, int height, Color color) {
        super(x, y, width, height, color);
    }

    @Override
    public void draw() {
        Canvas.PEN.setColor(color);
        Canvas.PEN.fillOval(x, y, width, height);
        Canvas.PEN.setColor(Color.BLACK);
        Canvas.PEN.drawOval(x, y, width, height);
    }
}
