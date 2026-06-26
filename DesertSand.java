package camel;

/**
 * Authors: Frank Kofi Awen, extended for Lab 3
 * Date: 2024
 * Purpose: Represents the desert sand ground with a dot texture overlay.
 * Public methods:
 *   - draw(): draws the sand rectangle with texture
 */

import java.awt.Color;

public class DesertSand {

    private int x;
    private int y;
    private int width;
    private int height;

    public DesertSand(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public void draw() {
        Canvas.PEN.setColor(new Color(238, 214, 175));
        Canvas.PEN.fillRect(x, y, width, height);
        Canvas.PEN.setColor(new Color(210, 180, 140));
        for (int i = 0; i < 300; i++) {
            int dotX = x + (int)(Math.random() * width);
            int dotY = y + (int)(Math.random() * height);
            Canvas.PEN.fillOval(dotX, dotY, 2, 2);
        }
    }
}
