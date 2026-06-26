package camel;

/**
 * Authors: Frank Kofi Awen, extended for Lab 3
 * Date: 2024
 * Purpose: Represents a cloud composed of three overlapping ovals.
 * Public methods:
 *   - draw(): draws the cloud shape
 */

import java.awt.Color;

public class Cloud {

    private int x;
    private int y;
    private int width;
    private int height;

    public Cloud(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public void draw() {
        Canvas.PEN.setColor(Color.WHITE);
        Canvas.PEN.fillOval(x, y, width, height);
        Canvas.PEN.fillOval(x + width / 3, y - height / 3, width, height);
        Canvas.PEN.fillOval(x + width * 2 / 3, y, width, height);
    }
}
