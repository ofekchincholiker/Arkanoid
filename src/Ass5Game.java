import GameSettings.Game;
import GameSettings.GameOverScreen;
import GameSettings.SplashScreen;
import biuoop.GUI;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.lang.reflect.Field;
import javax.swing.JFrame;

/**
 * This class initializes and runs the game with the default settings.
 */
public class Ass5Game {

    public static void main(String[] args) {
        GUI gui = new GUI("Arkanoid", 800, 600);
        setWindowIcon(gui);
        new SplashScreen(gui).show();
        while (true) {
            Game game = new Game(gui);
            game.initialize();
            int score = game.run();
            new GameOverScreen(gui, score).show();
        }
    }

    private static void setWindowIcon(GUI gui) {
        try {
            JFrame frame = null;
            for (Field f : gui.getClass().getDeclaredFields()) {
                if (f.getType() == JFrame.class) {
                    f.setAccessible(true);
                    frame = (JFrame) f.get(gui);
                    break;
                }
            }
            if (frame == null) {
                return;
            }
            BufferedImage icon = new BufferedImage(64, 64, BufferedImage.TYPE_INT_ARGB);
            Graphics2D g = icon.createGraphics();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g.setColor(new Color(7, 90, 130));
            g.fillRect(0, 0, 64, 64);
            g.setColor(Color.WHITE);
            g.fillOval(25, 16, 14, 14);
            g.setColor(new Color(244, 220, 0));
            g.fillRect(10, 46, 44, 10);
            g.setColor(new Color(200, 160, 0));
            g.drawRect(10, 46, 44, 10);
            g.dispose();
            frame.setIconImage(icon);
        } catch (Exception e) {
            // silently ignore if reflection fails
        }
    }
}
