package camel;

/**
 * Authors: Frank Kofi Awen, extended for Lab 3
 * Date: 2024
 * Purpose: Represents the body of a camel. Aggregates Leg (x4), Hump (x2), and Neck.
 *          Draws the oval torso plus all owned parts.
 * Public methods:
 *   - draw(): draws the body oval, legs, humps, and neck
 */

import java.awt.Color;

public class Body {

    private int x;
    private int y;
    private int width;
    private int height;
    private Color color;

    private Hump hump1;
    private Hump hump2;
    private Neck neck;
    private Leg frontLeftLeg;
    private Leg frontRightLeg;
    private Leg backLeftLeg;
    private Leg backRightLeg;

    public Body(int x, int y, int width, int height, CamelColor camelColor, boolean largeHumps) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.color = camelColor.getBodyColor();

        int humpW = largeHumps ? width / 3 : width / 4;
        int humpH = largeHumps ? height * 3 / 4 : height / 2;

        if (largeHumps) {
            hump1 = new FlatHump(x + width / 4, y - humpH / 2, humpW, humpH, camelColor.getHumpColor());
            hump2 = new FlatHump(x + width / 2, y - humpH * 2 / 5, humpW, humpH, camelColor.getHumpColor());
        } else {
            hump1 = new RoundedHump(x + width / 4, y - humpH / 2, humpW, humpH, camelColor.getHumpColor());
            hump2 = new RoundedHump(x + width / 2, y - humpH * 2 / 5, humpW, humpH, camelColor.getHumpColor());
        }

        neck = new Neck(x + width * 3 / 4, y - height / 2, width / 6, height, color);

        frontLeftLeg = new Leg(x + width / 6, y + height - height / 4, width / 8, height, true, color);
        frontRightLeg = new Leg(x + width / 3, y + height - height / 4, width / 8, height, false, color);
        backLeftLeg = new Leg(x + width * 2 / 3, y + height - height / 4, width / 8, height, true, color);
        backRightLeg = new Leg(x + width * 5 / 6, y + height - height / 4, width / 8, height, false, color);
    }

    public void draw() {
        backLeftLeg.draw();
        backRightLeg.draw();

        Canvas.PEN.setColor(color);
        Canvas.PEN.fillOval(x, y, width, height);
        Canvas.PEN.setColor(Color.BLACK);
        Canvas.PEN.drawOval(x, y, width, height);

        hump1.draw();
        hump2.draw();
        neck.draw();
        frontLeftLeg.draw();
        frontRightLeg.draw();
    }
}
