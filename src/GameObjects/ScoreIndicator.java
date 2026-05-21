package GameObjects;
import biuoop.DrawSurface;
import java.awt.Color;
import GameSettings.Counter;

/**
 * The ScoreIndicator class implements Sprite and represents a score indicator
 * displaying the current score on the screen.
 */
public class ScoreIndicator implements Sprite {
    private Counter score;
    private static final int SCORE_TEXT_SIZE = 20;
    private static final int SCORE_TEXT_X = 350;
    private static final int SCORE_TEXT_Y = 20;

    /**
     * Constructor for ScoreIndicator.
     *
     * @param score the Counter object representing the score.
     */
    public ScoreIndicator(Counter score) {
        this.score = score;
    }

    /**
     * Draws the score indicator on the given DrawSurface.
     *
     * @param surface the DrawSurface on which to draw the score indicator.
     */
    @Override
    public void drawOn(DrawSurface surface) {
        surface.setColor(Color.black);
        String scoreText = "Score: " + this.score.getValue();
        surface.drawText(SCORE_TEXT_X, SCORE_TEXT_Y, scoreText, SCORE_TEXT_SIZE);
    }

    /**
     * Notifies the score indicator that time has passed.
     */
    @Override
    public void timePassed() {
        // Currently no action needed on time passed
    }
}
