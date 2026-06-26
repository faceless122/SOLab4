package camel;

/**
 * Authors: Frank Kofi Awen, Isaac Owusu Apraku
 * Date: 2024
 * Purpose: Concrete decorator (accessory 1) that draws a saddle on the
 *          camel's back between the two humps, with a girth strap below.
 *          Saddle position and size are proportional to the camel's
 *          bounding rectangle so it scales with any camel size.
 * Public methods:
 *   - draw(): draws the wrapped camel, then overlays the saddle and strap
 */

import java.awt.Color;

public class SaddleDecorator extends CamelDecorator {

    private static final Color SADDLE_COLOR = new Color(101, 55, 0);
    private static final Color STRAP_COLOR = new Color(60, 30, 0);

    public SaddleDecorator(CamelDrawable wrapped) {
        super(wrapped);
    }

    @Override
    public void draw() {
        wrapped.draw();

        // Saddle sits between the two humps at roughly 40% along the body
        int saddleX = address().x + width() * 2 / 5;
        int saddleY = address().y - height() / 6;
        int saddleW = width() / 4;
        int saddleH = height() / 5;

        // Saddle seat
        Canvas.PEN.setColor(SADDLE_COLOR);
        Canvas.PEN.fillRoundRect(saddleX, saddleY, saddleW, saddleH, 8, 8);
        Canvas.PEN.setColor(Color.BLACK);
        Canvas.PEN.drawRoundRect(saddleX, saddleY, saddleW, saddleH, 8, 8);

        // Girth strap hanging down from the centre of the saddle
        int strapX = saddleX + saddleW / 2 - 2;
        int strapY = saddleY + saddleH;
        int strapH = height() / 4;
        Canvas.PEN.setColor(STRAP_COLOR);
        Canvas.PEN.fillRect(strapX, strapY, 4, strapH);
        Canvas.PEN.setColor(Color.BLACK);
        Canvas.PEN.drawRect(strapX, strapY, 4, strapH);
    }
}
