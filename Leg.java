package camel;

/**
 * Authors: Frank Kofi Awen, extended for Lab 3
 * Date: 2024
 * Purpose: Represents a leg of a camel with an optional knee bump and a hoof.
 * Public methods:
 *   - draw(): draws the leg rectangle, knee (if applicable), and hoof
 */

import java.awt.Color;

public class Leg {

    private int x;
    private int y;
    private int width;
    private int height;
    private boolean hasKnee;
    private Color color;

    public Leg(int x, int y, int width, int height, boolean hasKnee, Color color) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.hasKnee = hasKnee;
        this.color = color;
    }

    public void draw() {
        Canvas.PEN.setColor(color);
        Canvas.PEN.fillRect(x, y, width, height);
        Canvas.PEN.setColor(Color.BLACK);
        Canvas.PEN.drawRect(x, y, width, height);

        if (hasKnee) {
            Canvas.PEN.setColor(color.darker());
            Canvas.PEN.fillOval(x - 2, y + height / 3, width + 4, width + 4);
            Canvas.PEN.setColor(Color.BLACK);
            Canvas.PEN.drawOval(x - 2, y + height / 3, width + 4, width + 4);
        }

        Canvas.PEN.setColor(Color.DARK_GRAY);
        Canvas.PEN.fillRect(x, y + height - 12, width, 12);
    }
}
