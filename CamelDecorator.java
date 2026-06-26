package camel;

/**
 * Authors: Frank Kofi Awen, Isaac Owusu Apraku
 * Date: 2024
 * Purpose: Abstract base class for all camel decorators (Decorator pattern).
 *          Holds a reference to any CamelDrawable and forwards all interface
 *          calls to it. Concrete subclasses override draw() to paint their
 *          decoration after calling wrapped.draw().
 * Public methods:
 *   - draw(): delegates to wrapped component (overridden by subclasses)
 *   - address(): delegates to wrapped component
 *   - width(): delegates to wrapped component
 *   - height(): delegates to wrapped component
 */

import java.awt.Point;

public abstract class CamelDecorator implements CamelDrawable {

    protected CamelDrawable wrapped;

    public CamelDecorator(CamelDrawable wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public void draw() {
        wrapped.draw();
    }

    @Override
    public Point address() {
        return wrapped.address();
    }

    @Override
    public int width() {
        return wrapped.width();
    }

    @Override
    public int height() {
        return wrapped.height();
    }
}
