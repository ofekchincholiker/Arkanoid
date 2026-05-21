package GameSettings;
import GameObjects.Ball;
import GameObjects.Block;
import GameObjects.HitListener;


/**
 * ScoreTrackingListener class tracks scores when a block is hit.
 */
public class ScoreTrackingListener implements HitListener {
    private Counter currentScore;

    /**
     * Constructs a ScoreTrackingListener object with a given score counter.
     *
     * @param scoreCounter the Counter object to track the score.
     */
    public ScoreTrackingListener(Counter scoreCounter) {
        this.currentScore = scoreCounter;
    }

    /**
     * Updates the score when a block is hit.
     *
     * @param beingHit the Block that is being hit.
     * @param hitter   the Ball that hits the block.
     */
    public void hitEvent(Block beingHit, Ball hitter) {

        if (!beingHit.ballColorMatch(hitter)) {
            currentScore.increase(5);
        }

    }
}
