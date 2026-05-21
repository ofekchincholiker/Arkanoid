package GameSettings;
import GameObjects.Ball;
import GameObjects.HitListener;
import GameObjects.Block;

/**
 * The BallRemover class implements HitListener and is responsible for removing balls from the game
 * when they hit a death region (Block) and updating the ball counter.
 */
public class BallRemover implements HitListener {
    private Game game;
    private Counter ballsCounter;

    /**
     * Constructs a BallRemover with the specified game and balls counter.
     *
     * @param game         the game instance where the balls are being removed from.
     * @param ballsCounter the counter keeping track of the remaining balls.
     */
    public BallRemover(Game game, Counter ballsCounter) {
        this.game = game;
        this.ballsCounter = ballsCounter;
    }

    /**
     * Handles the event when a ball hits a death region (Block). Removes the ball from the game
     * and decreases the ball counter.
     *
     * @param deathRegion the block representing the death region.
     * @param ball        the ball that hit the death region.
     */
    @Override
    public void hitEvent(Block deathRegion, Ball ball) {
        ball.removeFromGame(game);
        ballsCounter.decrease(1);
    }
}
