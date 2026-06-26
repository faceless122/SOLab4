package camel;

/**
 * Authors: Frank Kofi Awen, Isaac Owusu Apraku
 * Date: 2024
 * Purpose: Concrete decorator that gives the camel blue eyes.
 *          After delegating to the wrapped component, it repaints the iris
 *          using coordinates identical to those in Head and Eye so the
 *          overlay sits exactly on the drawn eye.
 * Public methods:
 *   - draw(): draws the wrapped camel, then overlays a blue iris
 */

import java.awt.Color;

public class BlueEyeDecorator extends CamelDecorator {

    private static final Color IRIS_COLOR = new Color(30, 100, 220);

    public BlueEyeDecorator(CamelDrawable wrapped) {
        super(wrapped);
    }

    @Override
    public void draw() {
        wrapped.draw();

        // Head position: mirrors Camel.buildParts()
        int headX = address().x + width() * 4 / 5;
        int headY = address().y - height() * 2 / 3;

        // Eye position: mirrors Head constructor new Eye(x+15, y+15, 10, 12)
        int eyeX = headX + 15;
        int eyeY = headY + 15;
        int eyeW = 10;
        int eyeH = 12;

        // Repaint sclera, iris, and outline on top of the existing eye
        Canvas.PEN.setColor(Color.WHITE);
        Canvas.PEN.fillOval(eyeX, eyeY, eyeW, eyeH);
        Canvas.PEN.setColor(IRIS_COLOR);
        Canvas.PEN.fillOval(eyeX + eyeW / 3, eyeY + eyeH / 3,
                eyeW / 2, eyeH / 2);
        Canvas.PEN.setColor(Color.BLACK);
        Canvas.PEN.drawOval(eyeX, eyeY, eyeW, eyeH);
    }
}
