package GameSettings;

import biuoop.DrawSurface;
import biuoop.GUI;
import biuoop.KeyboardSensor;
import biuoop.Sleeper;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.image.BufferedImage;

public class GameOverScreen {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final Color DARK_BLUE = new Color(7, 90, 130);
    private static final Color YELLOW = new Color(244, 220, 0);

    private final GUI gui;
    private final KeyboardSensor keyboard;
    private final Sleeper sleeper;
    private final int score;

    public GameOverScreen(GUI gui, int score) {
        this.gui = gui;
        this.keyboard = gui.getKeyboardSensor();
        this.sleeper = new Sleeper();
        this.score = score;
    }

    public void show() {
        sleeper.sleepFor(400);
        int msPerFrame = 1000 / 60;
        while (true) {
            long start = System.currentTimeMillis();
            DrawSurface d = gui.getDrawSurface();
            draw(d);
            gui.show(d);
            if (keyboard.isPressed(KeyboardSensor.SPACE_KEY)) {
                break;
            }
            long left = msPerFrame - (System.currentTimeMillis() - start);
            if (left > 0) {
                sleeper.sleepFor(left);
            }
        }
    }

    private void draw(DrawSurface d) {
        d.setColor(DARK_BLUE);
        d.fillRectangle(0, 0, WIDTH, HEIGHT);

        d.setColor(Color.GRAY);
        d.fillRectangle(0, 0, WIDTH, 30);
        d.fillRectangle(0, 30, 30, HEIGHT - 30);
        d.fillRectangle(770, 30, 30, HEIGHT - 30);

        d.setColor(Color.WHITE);
        d.drawText(cx("GAME OVER", 90), 240, "GAME OVER", 90);

        String scoreText = "Score: " + score;
        d.setColor(YELLOW);
        d.drawText(cx(scoreText, 46), 330, scoreText, 46);

        boolean blink = (System.currentTimeMillis() / 600) % 2 == 0;
        if (blink) {
            d.setColor(Color.WHITE);
            d.drawText(cx("PRESS SPACE TO PLAY AGAIN", 30), 430, "PRESS SPACE TO PLAY AGAIN", 30);
        }
    }

    private int cx(String text, int size) {
        BufferedImage img = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB);
        java.awt.Graphics g = img.getGraphics();
        FontMetrics fm = g.getFontMetrics(new Font(g.getFont().getName(), g.getFont().getStyle(), size));
        int w = fm.stringWidth(text);
        g.dispose();
        return (WIDTH - w) / 2;
    }
}
