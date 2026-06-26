package camel;

/**
 * Authors: Frank Kofi Awen, extended for Lab 3
 * Date: 2024
 * Purpose: Represents the eye of a camel with a white sclera and dark pupil.
 * Public methods:
 *   - draw(): draws the eye oval and pupil
 */

import java.awt.Color;

public class Eye {

    private int x;
    private int y;
    private int width;
    private int height;

    public Eye(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public void draw() {
        Canvas.PEN.setColor(Color.WHITE);
        Canvas.PEN.fillOval(x, y, width, height);
        Canvas.PEN.setColor(Color.BLACK);
        Canvas.PEN.fillOval(x + width / 3, y + height / 3, width / 2, height / 2);
        Canvas.PEN.drawOval(x, y, width, height);
    }
}
