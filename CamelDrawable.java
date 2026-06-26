package camel;

/**
 * Authors: Frank Kofi Awen, Isaac Owusu Apraku
 * Date: 2024
 * Purpose: Component interface for the Decorator pattern.
 *          Implemented by Camel (concrete component) and CamelDecorator
 *          (abstract decorator base), making decorators and the bare camel
 *          interchangeable and infinitely stackable.
 *          Uses the same address/width/height API as LocatedRectangle so
 *          all decorators can derive drawing positions consistently.
 * Public methods:
 *   - draw(): draws the object, with any decorations added by wrappers
 *   - address(): returns the top-left Point of the bounding rectangle
 *   - width(): returns the width of the bounding rectangle
 *   - height(): returns the height of the bounding rectangle
 */

import java.awt.Point;

public interface CamelDrawable {

    void draw();

    Point address();

    int width();

    int height();
}
