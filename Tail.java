package camel;

/**
 * Authors: Frank Kofi Awen, extended for Lab 3
 * Date: 2024
 * Purpose: Represents the tail of a camel with a tuft at the end.
 * Public methods:
 *   - draw(): draws the tail oval and tuft
 */

import java.awt.Color;

public class Tail {

    private int x;
    private int y;
    private int width;
    private int height;

    public Tail(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public void draw() {
        Canvas.PEN.setColor(new Color(160, 82, 45));
        Canvas.PEN.fillOval(x, y, width, height);
        Canvas.PEN.setColor(Color.DARK_GRAY);
        Canvas.PEN.fillOval(x - width / 3, y + height - width, width, width);
    }
}
