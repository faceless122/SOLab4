package camel;

/**
 * Authors: Frank Kofi Awen, extended for Lab 3
 * Date: 2024
 * Purpose: Represents the sun in the sky with radiating rays.
 * Public methods:
 *   - draw(): draws the sun circle and its rays
 */

import java.awt.Color;

public class Sun {

    private int x;
    private int y;
    private int radius;

    public Sun(int x, int y, int radius) {
        this.x = x;
        this.y = y;
        this.radius = radius;
    }

    public void draw() {
        Canvas.PEN.setColor(new Color(255, 223, 0));
        Canvas.PEN.fillOval(x, y, radius, radius);
        Canvas.PEN.setColor(Color.BLACK);
        Canvas.PEN.drawOval(x, y, radius, radius);

        Canvas.PEN.setColor(new Color(255, 200, 0));
        for (int i = 0; i < 12; i++) {
            double angle = i * Math.PI * 2 / 12;
            int x1 = x + radius / 2 + (int)(Math.cos(angle) * (radius + 5));
            int y1 = y + radius / 2 + (int)(Math.sin(angle) * (radius + 5));
            int x2 = x + radius / 2 + (int)(Math.cos(angle) * (radius + 20));
            int y2 = y + radius / 2 + (int)(Math.sin(angle) * (radius + 20));
            Canvas.PEN.drawLine(x1, y1, x2, y2);
        }
    }
}
