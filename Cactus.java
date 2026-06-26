package camel;

/**
 * Authors: Frank Kofi Awen, extended for Lab 3
 * Date: 2024
 * Purpose: Represents a cactus with a trunk, two arms, and spines.
 * Public methods:
 *   - draw(): draws the cactus trunk, arms, and spines
 */

import java.awt.Color;

public class Cactus {

    private int x;
    private int y;
    private int height;

    public Cactus(int x, int y, int height) {
        this.x = x;
        this.y = y;
        this.height = height;
    }

    public void draw() {
        Canvas.PEN.setColor(new Color(34, 139, 34));
        Canvas.PEN.fillRect(x, y, 15, height);
        Canvas.PEN.setColor(Color.BLACK);
        Canvas.PEN.drawRect(x, y, 15, height);

        Canvas.PEN.setColor(new Color(34, 139, 34));
        Canvas.PEN.fillRect(x - 12, y + 20, 12, 40);
        Canvas.PEN.setColor(Color.BLACK);
        Canvas.PEN.drawRect(x - 12, y + 20, 12, 40);

        Canvas.PEN.setColor(new Color(34, 139, 34));
        Canvas.PEN.fillRect(x + 15, y + 30, 12, 35);
        Canvas.PEN.setColor(Color.BLACK);
        Canvas.PEN.drawRect(x + 15, y + 30, 12, 35);

        Canvas.PEN.setColor(new Color(144, 238, 144));
        for (int i = 0; i < height / 15; i++) {
            Canvas.PEN.drawLine(x + 15, y + 10 + i * 15, x + 22, y + 10 + i * 15);
            Canvas.PEN.drawLine(x, y + 10 + i * 15, x - 7, y + 10 + i * 15);
        }
    }
}
