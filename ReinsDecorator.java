package camel;

/**
 * Authors: Frank Kofi Awen, Isaac Owusu Apraku
 * Date: 2024
 * Purpose: Concrete decorator (accessory 2) that draws a halter and reins
 *          on the camel. The halter is a coloured oval around the lower
 *          part of the head; the reins run from the snout back to the neck
 *          base. Coordinates are derived from the same formulae used by
 *          Head and Body so the overlay aligns with any camel size.
 * Public methods:
 *   - draw(): draws the wrapped camel, then overlays the halter and reins
 */

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

public class ReinsDecorator extends CamelDecorator {

    private static final Color HALTER_COLOR = new Color(220, 100, 0);
    private static final Color REIN_COLOR = new Color(180, 80, 0);

    public ReinsDecorator(CamelDrawable wrapped) {
        super(wrapped);
    }

    @Override
    public void draw() {
        wrapped.draw();

        // Head position: mirrors Camel.buildParts()
        int headX = address().x + width() * 4 / 5;
        int headY = address().y - height() * 2 / 3;
        int headW = width() / 4;
        int headH = height() / 3;

        // Halter sits across the lower third of the head
        int halterY = headY + headH * 2 / 3;

        // Rein end at neck base: mirrors Body constructor neck position
        int neckBaseX = address().x + width() * 3 / 4;
        int neckBaseY = address().y - height() / 2 + height();

        if (Canvas.PEN instanceof Graphics2D) {
            Graphics2D g2 = (Graphics2D) Canvas.PEN;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            // Halter oval
            g2.setColor(HALTER_COLOR);
            g2.setStroke(new BasicStroke(3f));
            g2.drawOval(headX + 2, halterY, headW - 4, headH / 4);

            // Rein line from snout area back to neck base
            g2.setColor(REIN_COLOR);
            g2.setStroke(new BasicStroke(2f));
            g2.drawLine(headX + headW / 2, halterY + headH / 8,
                    neckBaseX, neckBaseY);

            g2.setStroke(new BasicStroke(1f));
        } else {
            // Fallback for non-Graphics2D contexts
            Canvas.PEN.setColor(HALTER_COLOR);
            Canvas.PEN.drawOval(headX + 2, halterY, headW - 4, headH / 4);
            Canvas.PEN.setColor(REIN_COLOR);
            Canvas.PEN.drawLine(headX + headW / 2, halterY + headH / 8,
                    neckBaseX, neckBaseY);
        }
    }
}
