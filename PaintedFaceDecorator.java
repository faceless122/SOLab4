package camel;

/**
 * Authors: Frank Kofi Awen, Isaac Owusu Apraku
 * Date: 2024
 * Purpose: Concrete decorator that paints the camel's face a chosen colour.
 *          Supports RED and PURPLE via the inner FaceColor enum. After
 *          delegating draw(), it overlays a semi-transparent filled oval on
 *          the head using Graphics2D AlphaComposite, then redraws the outline.
 * Public methods:
 *   - draw(): draws the wrapped camel, then overlays the face paint
 */

import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Graphics2D;

public class PaintedFaceDecorator extends CamelDecorator {

    public enum FaceColor {
        RED, PURPLE
    }

    private static final float ALPHA = 0.45f;

    private FaceColor faceColor;

    public PaintedFaceDecorator(CamelDrawable wrapped, FaceColor faceColor) {
        super(wrapped);
        this.faceColor = faceColor;
    }

    @Override
    public void draw() {
        wrapped.draw();

        // Head position: mirrors Camel.buildParts()
        int headX = address().x + width() * 4 / 5;
        int headY = address().y - height() * 2 / 3;
        int headW = width() / 4;
        int headH = height() / 3;

        // Select paint colour from enum value
        Color paint;
        if (faceColor == FaceColor.RED) {
            paint = new Color(200, 40, 40);
        } else {
            paint = new Color(140, 40, 200);
        }

        // Draw semi-transparent wash with Graphics2D; fallback for plain Graphics
        if (Canvas.PEN instanceof Graphics2D) {
            Graphics2D g2 = (Graphics2D) Canvas.PEN;
            g2.setComposite(
                    AlphaComposite.getInstance(AlphaComposite.SRC_OVER, ALPHA));
            g2.setColor(paint);
            g2.fillOval(headX, headY, headW, headH);
            g2.setComposite(
                    AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1.0f));
        } else {
            Canvas.PEN.setColor(paint);
            Canvas.PEN.fillOval(headX, headY, headW, headH);
        }

        // Restore crisp head outline on top of the colour wash
        Canvas.PEN.setColor(Color.BLACK);
        Canvas.PEN.drawOval(headX, headY, headW, headH);
    }
}
