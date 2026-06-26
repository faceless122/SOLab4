package camel;

/**
 * Authors: Lab 3
 * Date: 2024
 * Purpose: A flat (trapezoid) hump variant for a camel. Extends Hump.
 * Public methods:
 *   - draw(): draws the hump as a filled polygon trapezoid
 */

import java.awt.Color;

public class FlatHump extends Hump {

    public FlatHump(int x, int y, int width, int height, Color color) {
        super(x, y, width, height, color);
    }

    @Override
    public void draw() {
        int[] xPoints = {x, x + width / 5, x + width * 4 / 5, x + width};
        int[] yPoints = {y + height, y + height / 4, y + height / 4, y + height};
        Canvas.PEN.setColor(color);
        Canvas.PEN.fillPolygon(xPoints, yPoints, 4);
        Canvas.PEN.setColor(Color.BLACK);
        Canvas.PEN.drawPolygon(xPoints, yPoints, 4);
    }
}
