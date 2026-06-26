package camel;

/**
 * Authors: Frank Kofi Awen, extended for Lab 3
 * Date: 2024
 * Purpose: Represents the snout of a camel with nostrils, with configurable colour.
 * Public methods:
 *   - draw(): draws the snout oval and two nostrils
 */

import java.awt.Color;

public class Snout {

    private int x;
    private int y;
    private int width;
    private int height;
    private Color color;

    public Snout(int x, int y, int width, int height, Color color) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.color = color;
    }

    public void draw() {
        Canvas.PEN.setColor(color.darker());
        Canvas.PEN.fillOval(x, y, width, height);
        Canvas.PEN.setColor(Color.BLACK);
        Canvas.PEN.drawOval(x, y, width, height);
        Canvas.PEN.fillOval(x + width - 15, y + height / 2, 4, 4);
        Canvas.PEN.fillOval(x + width - 8, y + height / 2, 4, 4);
    }
}
