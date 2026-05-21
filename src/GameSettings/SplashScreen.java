package GameSettings;

import biuoop.DrawSurface;
import biuoop.GUI;
import biuoop.KeyboardSensor;
import biuoop.Sleeper;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.image.BufferedImage;

public class SplashScreen {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;

    private final GUI gui;
    private final KeyboardSensor keyboard;
    private final Sleeper sleeper;

    private double ballX = 400, ballY = 380;
    private double vx = 3, vy = -2.5;
    private static final int BALL_R = 6;

    public SplashScreen(GUI gui) {
        this.gui = gui;
        this.keyboard = gui.getKeyboardSensor();
        this.sleeper = new Sleeper();
    }

    public void show() {
        int msPerFrame = 1000 / 60;
        while (true) {
            long start = System.currentTimeMillis();

            // bounce ball between the decorative blocks area and the paddle area
            ballX += vx;
            ballY += vy;
            if (ballX - BALL_R <= 30 || ballX + BALL_R >= 770) {
                vx = -vx;
                ballX = Math.max(30 + BALL_R, Math.min(770 - BALL_R, ballX));
            }
            if (ballY - BALL_R <= 30 || ballY + BALL_R >= 500) {
                vy = -vy;
                ballY = Math.max(30 + BALL_R, Math.min(500 - BALL_R, ballY));
            }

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
        d.setColor(new Color(7, 90, 130));
        d.fillRectangle(0, 0, WIDTH, HEIGHT);

        // Gray border (same as the game)
        d.setColor(Color.GRAY);
        d.fillRectangle(0, 0, WIDTH, 30);        // top
        d.fillRectangle(0, 30, 30, HEIGHT - 30); // left
        d.fillRectangle(770, 30, 30, HEIGHT - 30); // right

        // Decorative blocks - two rows, same style as in-game blocks
        Color[] row1 = {Color.CYAN, Color.RED, Color.YELLOW, Color.GREEN, Color.BLUE, Color.ORANGE,
                        Color.CYAN, Color.RED, Color.YELLOW, Color.GREEN, Color.BLUE, Color.ORANGE};
        Color[] row2 = {Color.RED, Color.YELLOW, Color.GREEN, Color.BLUE, Color.ORANGE, Color.CYAN,
                        Color.RED, Color.YELLOW, Color.GREEN, Color.BLUE, Color.ORANGE, Color.CYAN};
        int bw = 61, bh = 22;
        int bStartX = 35;
        for (int i = 0; i < 12; i++) {
            int x = bStartX + i * bw;
            d.setColor(row1[i]);
            d.fillRectangle(x, 50, bw - 1, bh);
            d.setColor(Color.BLACK);
            d.drawRectangle(x, 50, bw - 1, bh);

            d.setColor(row2[i]);
            d.fillRectangle(x, 73, bw - 1, bh);
            d.setColor(Color.BLACK);
            d.drawRectangle(x, 73, bw - 1, bh);
        }

        // Title - big and bold, classic yellow
        int titleX = cx("ARKANOID", 90);
        d.setColor(new Color(244, 220, 0));
        d.drawText(titleX, 220, "ARKANOID", 90);

        // Thin white underline centered under title
        int titleW = tw("ARKANOID", 90);
        d.setColor(Color.WHITE);
        d.fillRectangle(titleX, 228, titleW, 3);

        // Animated ball (white, like in the game)
        d.setColor(Color.WHITE);
        d.fillCircle((int) ballX, (int) ballY, BALL_R);

        // Static mini paddle centered under ball area
        d.setColor(new Color(244, 220, 0));
        d.fillRectangle(350, 490, 100, 12);
        d.setColor(Color.BLACK);
        d.drawRectangle(350, 490, 100, 12);

        // Blinking "PRESS SPACE TO START"
        boolean blink = (System.currentTimeMillis() / 600) % 2 == 0;
        if (blink) {
            d.setColor(Color.WHITE);
            d.drawText(cx("PRESS SPACE TO START", 28), 370, "PRESS SPACE TO START", 28);
        }

        // Controls hint
        d.setColor(Color.GRAY);
        d.drawText(cx("USE  <--  -->  TO MOVE", 18), 560, "USE  <--  -->  TO MOVE", 18);
    }

    private int cx(String text, int size) {
        return (WIDTH - tw(text, size)) / 2;
    }

    private int tw(String text, int size) {
        BufferedImage img = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB);
        java.awt.Graphics g = img.getGraphics();
        FontMetrics fm = g.getFontMetrics(new Font(g.getFont().getName(), g.getFont().getStyle(), size));
        int w = fm.stringWidth(text);
        g.dispose();
        return w;
    }
}
