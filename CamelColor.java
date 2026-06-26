package camel;

/**
 * Authors: Lab 3
 * Date: 2024
 * Purpose: Defines colour variants for a camel, supporting cycling through options.
 * Public methods:
 *   - next(): returns the next colour in the cycle
 *   - getBodyColor(): returns the body Color
 *   - getHumpColor(): returns the hump Color
 */

import java.awt.Color;

public enum CamelColor {

    BROWN(new Color(160, 82, 45), new Color(139, 69, 19)),
    TAN(new Color(210, 180, 140), new Color(188, 143, 100)),
    DARK_BROWN(new Color(101, 55, 0), new Color(80, 40, 0)),
    SANDY(new Color(238, 214, 175), new Color(210, 180, 130));

    private final Color bodyColor;
    private final Color humpColor;

    CamelColor(Color bodyColor, Color humpColor) {
        this.bodyColor = bodyColor;
        this.humpColor = humpColor;
    }

    public Color getBodyColor() {
        return bodyColor;
    }

    public Color getHumpColor() {
        return humpColor;
    }

    public CamelColor next() {
        CamelColor[] values = CamelColor.values();
        return values[(this.ordinal() + 1) % values.length];
    }
}
