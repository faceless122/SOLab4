package camel;

/**
 * Authors: Frank Kofi Awen, Isaac Owusu Apraku
 * Date: 2024
 * Purpose: Manages and draws all scene objects. Central entry point for GUI
 *          changes. Lab 4 extends the scene with a dedicated row of
 *          CamelDrawable objects that shows every decorator combination
 *          side by side as required by Task 2.
 * Public methods:
 *   - draw(): draws the entire scene
 *   - nextCamelColor(): cycles each base camel to its next colour variant
 *   - toggleDayNight(): switches between day and night sky
 *   - toggleHumpSize(): switches between RoundedHump and FlatHump
 *   - setCamelScale(int): resizes base camels via slider value (50-150)
 */

import java.awt.Color;
import java.util.ArrayList;

public class Application {

    private static final int BASE_WIDTH = 250;
    private static final int BASE_HEIGHT = 150;

    // Decorator row layout constants
    private static final int DEC_Y = 730;
    private static final int DEC_W = 165;
    private static final int DEC_H = 100;
    private static final int DEC_GAP = 205;

    private ArrayList<Camel> camels;
    private ArrayList<CamelDrawable> decoratedCamels;
    private DesertSand sand;
    private Sun sun;
    private Cloud cloud1;
    private Cloud cloud2;
    private Cloud cloud3;
    private Cactus cactus1;
    private Cactus cactus2;
    private Cactus cactus3;

    private boolean isDay;
    private boolean largeHumps;
    private int scale;

    public Application() {
        isDay = true;
        largeHumps = false;
        scale = 100;
        initScene();
    }

    private void initScene() {
        // Base camel row from Lab 3
        camels = new ArrayList<>();
        camels.add(new Camel(150, 380, scaledWidth(), scaledHeight()));
        camels.add(new Camel(550, 380, scaledWidth(), scaledHeight()));
        camels.add(new Camel(950, 380, scaledWidth(), scaledHeight()));

        // Add up to 5 additional non-overlapping random camels
        for (int i = 0; i < 5; i++) {
            int x = RandomNumber.between(1200, 1580);
            int y = RandomNumber.between(300, 430);
            int w = RandomNumber.between(80, 140);
            int h = RandomNumber.between(50, 90);
            Camel candidate = new Camel(x, y, w, h);

            boolean overlaps = false;
            for (Camel existing : camels) {
                if (candidate.intersects(existing)) {
                    overlaps = true;
                    break;
                }
            }

            if (!overlaps) {
                camels.add(candidate);
            }
        }

        camels.get(0).setColor(CamelColor.BROWN);
        camels.get(1).setColor(CamelColor.TAN);
        camels.get(2).setColor(CamelColor.DARK_BROWN);

        // Decorator demonstration row for Lab 4
        initDecoratedRow();

        // Scene background objects
        sand = new DesertSand(0, 550, 2500, 700);
        sun = new Sun(100, 80, 60);
        cloud1 = new Cloud(500, 100, 80, 50);
        cloud2 = new Cloud(900, 120, 70, 45);
        cloud3 = new Cloud(1350, 120, 70, 45);
        cactus1 = new Cactus(400, 500, 80);
        cactus2 = new Cactus(800, 510, 70);
        cactus3 = new Cactus(1300, 520, 90);
    }

    private void initDecoratedRow() {
        decoratedCamels = new ArrayList<>();
        int x = 20;

        // 1. Plain — no decorator
        decoratedCamels.add(new Camel(x, DEC_Y, DEC_W, DEC_H));
        x += DEC_GAP;

        // 2. Blue eyes only
        decoratedCamels.add(
            new BlueEyeDecorator(
                new Camel(x, DEC_Y, DEC_W, DEC_H)));
        x += DEC_GAP;

        // 3. Green eyes only
        decoratedCamels.add(
            new GreenEyeDecorator(
                new Camel(x, DEC_Y, DEC_W, DEC_H)));
        x += DEC_GAP;

        // 4. Red painted face only
        decoratedCamels.add(
            new PaintedFaceDecorator(
                new Camel(x, DEC_Y, DEC_W, DEC_H),
                PaintedFaceDecorator.FaceColor.RED));
        x += DEC_GAP;

        // 5. Purple painted face only
        decoratedCamels.add(
            new PaintedFaceDecorator(
                new Camel(x, DEC_Y, DEC_W, DEC_H),
                PaintedFaceDecorator.FaceColor.PURPLE));
        x += DEC_GAP;

        // 6. Saddle only
        decoratedCamels.add(
            new SaddleDecorator(
                new Camel(x, DEC_Y, DEC_W, DEC_H)));
        x += DEC_GAP;

        // 7. Reins only
        decoratedCamels.add(
            new ReinsDecorator(
                new Camel(x, DEC_Y, DEC_W, DEC_H)));
        x += DEC_GAP;

        // 8. Saddle + Reins stacked (accessories combined)
        decoratedCamels.add(
            new ReinsDecorator(
                new SaddleDecorator(
                    new Camel(x, DEC_Y, DEC_W, DEC_H))));
        x = 20;
        int y2 = DEC_Y + 180;

        // 9. Blue eyes + Saddle
        decoratedCamels.add(
            new BlueEyeDecorator(
                new SaddleDecorator(
                    new Camel(x, y2, DEC_W, DEC_H))));
        x += DEC_GAP;

        // 10. Green eyes + Red face
        decoratedCamels.add(
            new GreenEyeDecorator(
                new PaintedFaceDecorator(
                    new Camel(x, y2, DEC_W, DEC_H),
                    PaintedFaceDecorator.FaceColor.RED)));
        x += DEC_GAP;

        // 11. Blue eyes + Purple face + Reins
        decoratedCamels.add(
            new BlueEyeDecorator(
                new PaintedFaceDecorator(
                    new ReinsDecorator(
                        new Camel(x, y2, DEC_W, DEC_H)),
                    PaintedFaceDecorator.FaceColor.PURPLE)));
        x += DEC_GAP;

        // 12. All decorators combined (full demonstration)
        decoratedCamels.add(
            new GreenEyeDecorator(
                new PaintedFaceDecorator(
                    new ReinsDecorator(
                        new SaddleDecorator(
                            new Camel(x, y2, DEC_W, DEC_H))),
                    PaintedFaceDecorator.FaceColor.RED)));
    }

    public void draw() {
        // Sky background
        Color skyColor = isDay ? new Color(135, 206, 235) : new Color(10, 10, 50);
        Canvas.PEN.setColor(skyColor);
        Canvas.PEN.fillRect(0, 0, 2500, 1200);

        if (isDay) {
            sun.draw();
            cloud1.draw();
            cloud2.draw();
            cloud3.draw();
        } else {
            drawStars();
        }

        sand.draw();
        cactus1.draw();
        cactus2.draw();
        cactus3.draw();

        // Draw base Lab 3 camel row
        for (Camel c : camels) {
            c.draw();
        }

        // Draw Lab 4 decorator demonstration row
        Canvas.PEN.setColor(new Color(80, 40, 0));
        Canvas.PEN.drawString("Lab 4 - Decorator Pattern:", 20, 658);
        for (CamelDrawable cd : decoratedCamels) {
            cd.draw();
        }
    }

    private void drawStars() {
        Canvas.PEN.setColor(Color.WHITE);
        int[][] stars = {
            {300, 50}, {600, 30}, {900, 70}, {1200, 40}, {1500, 60},
            {200, 120}, {750, 90}, {1100, 110}, {1400, 80}, {450, 150}
        };
        for (int[] s : stars) {
            Canvas.PEN.fillOval(s[0], s[1], 3, 3);
        }
    }

    public void nextCamelColor() {
        for (Camel c : camels) {
            c.nextColor();
        }
    }

    public void toggleDayNight() {
        isDay = !isDay;
    }

    public void toggleHumpSize() {
        largeHumps = !largeHumps;
        for (Camel c : camels) {
            c.setLargeHumps(largeHumps);
        }
    }

    public void setCamelScale(int newScale) {
        this.scale = newScale;
        int[] xPositions = {150, 550, 950};
        for (int i = 0; i < 3 && i < camels.size(); i++) {
            camels.get(i).setSize(xPositions[i], 380, scaledWidth(), scaledHeight());
        }
    }

    private int scaledWidth() {
        return BASE_WIDTH * scale / 100;
    }

    private int scaledHeight() {
        return BASE_HEIGHT * scale / 100;
    }
}
