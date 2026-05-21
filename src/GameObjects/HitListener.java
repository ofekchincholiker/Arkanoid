package GameObjects;

/**
 * The HitListener interface represents an object that listens to hit events.
 */
public interface HitListener {

    /**
     * Handles a hit event, triggered when a ball hits a block.
     *
     * @param beingHit the block being hit.
     * @param hitter   the ball that hit the block.
     */
    void hitEvent(Block beingHit, Ball hitter);
}
