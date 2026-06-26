package camel;

/**
 * Authors: Frank Kofi Awen, extended for Lab 3
 * Date: 2024
 * Purpose: Represents the head of a camel. Aggregates Eye, Ear, and Snout.
 * Public methods:
 *   - draw(): draws the head oval plus all aggregated face parts
 */

import java.awt.Color;

public class Head {

    private int x;
    private int y;
    private int width;
    private int height;
    private Color color;

    private Eye eye;
    private Ear ear;
    private Snout snout;

    public Head(int x, int y, int width, int height, Color color) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.color = color;

        eye = new Eye(x + 15, y + 15, 10, 12);
        ear = new Ear(x + 5, y - 5, 20, 15, color);
        snout = new Snout(x + width / 2, y + height / 4, width / 2, height / 2, color);
    }

    public void draw() {
        Canvas.PEN.setColor(color);
        Canvas.PEN.fillOval(x, y, width, height);
        Canvas.PEN.setColor(Color.BLACK);
        Canvas.PEN.drawOval(x, y, width, height);
        ear.draw();
        snout.draw();
        eye.draw();
    }
}
