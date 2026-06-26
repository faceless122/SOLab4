package camel;

/**
 * Authors: Frank Kofi Awen, extended for Lab 3
 * Date: 2024
 * Purpose: Represents the neck of a camel with configurable colour.
 * Public methods:
 *   - draw(): draws the neck rectangle
 */

import java.awt.Color;

public class Neck {

    private int x;
    private int y;
    private int width;
    private int height;
    private Color color;

    public Neck(int x, int y, int width, int height, Color color) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.color = color;
    }

    public void draw() {
        Canvas.PEN.setColor(color);
        Canvas.PEN.fillRect(x, y, width, height);
        Canvas.PEN.setColor(Color.BLACK);
        Canvas.PEN.drawRect(x, y, width, height);
    }
}
