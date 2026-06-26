package camel;

/**
 * Authors: Frank Kofi Awen, Isaac Owusu Apraku
 * Date: 2024
 * Purpose: Interface for rectangular objects that can be positioned and drawn.
 *          Provides address (top-left Point), width, height, draw, and two
 *          intersection tests (with and without margin). Implemented by Camel.
 *
 * @author Björn Gottfried (original), adapted for camel package
 * @version 1.0
 * Public methods:
 *   - address(): returns the top-left Point of the bounding rectangle
 *   - width(): returns the width
 *   - height(): returns the height
 *   - draw(): draws the object
 *   - intersects(LocatedRectangle): true if bounding rectangles overlap
 *   - intersects(LocatedRectangle, int): true if overlap with given margin
 *   - leftOf(LocatedRectangle, int): true if this is left of other by margin
 *   - rightOf(LocatedRectangle, int): true if this is right of other by margin
 */

import java.awt.Point;

public interface LocatedRectangle {

    Point address();

    int width();

    int height();

    void draw();

    default boolean intersects(LocatedRectangle other) {
        return !doesNotIntersect(other, 0);
    }

    default boolean intersects(LocatedRectangle other, int margin) {
        return !doesNotIntersect(other, margin);
    }

    private boolean doesNotIntersect(LocatedRectangle other, int margin) {
        return leftOf(other, margin) || rightOf(other, margin)
                || above(other, margin) || below(other, margin);
    }

    default boolean leftOf(LocatedRectangle other, int margin) {
        return this.address().x + this.width() + margin < other.address().x;
    }

    default boolean rightOf(LocatedRectangle other, int margin) {
        return this.address().x > other.address().x + other.width() + margin;
    }

    private boolean above(LocatedRectangle other, int margin) {
        return this.address().y + this.height() + margin <= other.address().y;
    }

    private boolean below(LocatedRectangle other, int margin) {
        return this.address().y >= other.address().y + other.height() + margin;
    }
}
