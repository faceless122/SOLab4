package camel;

/**
 * Authors: Frank Kofi Awen, Isaac Owusu Apraku
 * Date: 2024
 * Purpose: Represents a complete camel. Implements CamelDrawable (Lab 4
 *          component interface) and LocatedRectangle (intersection interface).
 *          Aggregates Body, Head, and Tail only; those parts own their own
 *          sub-parts internally.
 * Public methods:
 *   - draw(): draws the camel
 *   - moveTo(int, int): moves the camel to a new position
 *   - setColor(CamelColor): sets the colour variant
 *   - nextColor(): cycles to the next colour variant
 *   - setLargeHumps(boolean): toggles hump shape on the body
 *   - setSize(int, int, int, int): repositions and resizes the camel
 *   - address(): returns the top-left Point of the bounding rectangle
 *   - width(): returns the width
 *   - height(): returns the height
 */

import java.awt.Point;

public class Camel implements CamelDrawable, LocatedRectangle {

    private int x;
    private int y;
    private int width;
    private int height;
    private CamelColor color;
    private boolean largeHumps;

    private Body body;
    private Head head;
    private Tail tail;

    public Camel(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.color = CamelColor.BROWN;
        this.largeHumps = false;
        buildParts();
    }

    private void buildParts() {
        body = new Body(x, y, width, height, color, largeHumps);
        head = new Head(x + width * 4 / 5, y - height * 2 / 3,
                width / 4, height / 3, color.getBodyColor());
        tail = new Tail(x, y + height / 2, width / 16, height);
    }

    @Override
    public void draw() {
        body.draw();
        head.draw();
        tail.draw();
    }

    public void moveTo(int newX, int newY) {
        this.x = newX;
        this.y = newY;
        buildParts();
    }

    public void setColor(CamelColor newColor) {
        this.color = newColor;
        buildParts();
    }

    public void nextColor() {
        color = color.next();
        buildParts();
    }

    public void setLargeHumps(boolean large) {
        largeHumps = large;
        buildParts();
    }

    public void setSize(int newX, int newY, int newWidth, int newHeight) {
        this.x = newX;
        this.y = newY;
        this.width = newWidth;
        this.height = newHeight;
        buildParts();
    }

    @Override
    public Point address() {
        return new Point(x, y);
    }

    @Override
    public int width() {
        return width;
    }

    @Override
    public int height() {
        return height;
    }
}
