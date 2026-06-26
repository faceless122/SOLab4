package camel;

/**
 * Authors: Frank Kofi Awen, extended for Lab 3
 * Date: 2024
 * Purpose: Represents the ear of a camel as a triangle with configurable colour.
 * Public methods:
 *   - draw(): draws the ear as a filled triangle polygon
 */

import java.awt.Color;

public class Ear {

    private int x;
    private int y;
    private int width;
    private int height;
    private Color color;

    public Ear(int x, int y, int width, int height, Color color) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.color = color;
    }

    public void draw() {
        int[] xPoints = {x, x + width / 2, x + width};
        int[] yPoints = {y + height, y, y + height};
        Canvas.PEN.setColor(color);
        Canvas.PEN.fillPolygon(xPoints, yPoints, 3);
        Canvas.PEN.setColor(Color.BLACK);
        Canvas.PEN.drawPolygon(xPoints, yPoints, 3);
    }
}
