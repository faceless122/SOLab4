package camel;

/**
 * Authors: Lab 3
 * Date: 2024
 * Purpose: Abstract base class for camel humps. Defines common position/size state
 *          and the moveToCln operation. Subclasses provide concrete draw() behaviour.
 * Public methods:
 *   - draw(): draws the hump (abstract)
 *   - moveToCln(int, int): repositions the hump by offset
 *   - getX(), getY(), getWidth(), getHeight(): accessors
 */

import java.awt.Color;

public abstract class Hump {

    protected int x;
    protected int y;
    protected int width;
    protected int height;
    protected Color color;

    public Hump(int x, int y, int width, int height, Color color) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.color = color;
    }

    public abstract void draw();

    public void moveToCln(int dx, int dy) {
        this.x += dx;
        this.y += dy;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }
}
