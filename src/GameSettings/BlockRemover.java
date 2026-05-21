package GameSettings;

import java.awt.Color;
import GameObjects.Ball;
import GameObjects.HitListener;
import GameObjects.Block;

/**
 * The BlockRemover class implements HitListener and is responsible for removing blocks from the game
 * when they are hit by a ball that does not match their color, and updating the remaining block count.
 * It also removes itself as a listener from the block being hit.
 */
public class BlockRemover implements HitListener {
    private Game game;
    private Counter remainingBlocks;

    /**
     * Constructs a BlockRemover with the specified game and remaining blocks counter.
     *
     * @param game            the game instance where the blocks are being removed from.
     * @param remainingBlocks the counter keeping track of the remaining blocks.
     */
    public BlockRemover(Game game, Counter remainingBlocks) {
        this.game = game;
        this.remainingBlocks = remainingBlocks;
    }

    /**
     * Handles the event when a block is hit by a ball. If the ball does not match the block's color,
     * removes the block from the game, decreases the remaining block count, and sets the ball's color
     * to the block's color.
     *
     * @param beingHit the block that was hit.
     * @param hitter   the ball that hit the block.
     */
    @Override
    public void hitEvent(Block beingHit, Ball hitter) {
        Color blockColor = beingHit.getCollisionRectangle().getColor();
        if (!beingHit.ballColorMatch(hitter)) {
            beingHit.removeHitListener(this);
            beingHit.removeFromGame(game);
            remainingBlocks.decrease(1);
            hitter.setColor(blockColor);
        }
    }
}
