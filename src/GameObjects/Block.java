package GameObjects;
import java.awt.Color;
import biuoop.DrawSurface;
import java.util.ArrayList;
import java.util.List;
import GameSettings.Game;

/**
 * The Block class represents a block in the game, implementing both Collidable and Sprite interfaces.
 */
public class Block implements Collidable, Sprite, HitNotifier {
    private final Rectangle rect;
    public static final double EPSILON = 1e-8;
    private List<HitListener> hitListeners;

    /**
     * Constructs a Block with the given rectangle.
     *
     * @param rect the rectangle representing the block.
     */
    public Block(Rectangle rect) {
        this.rect = rect;
        this.hitListeners = new ArrayList<>();
    }

    /**
     * Returns the collision rectangle of the block.
     *
     * @return the rectangle representing the block's collision area.
     */
    @Override
    public Rectangle getCollisionRectangle() {
        return rect;
    }

    /**
     * Notifies the block that a collision occurred at the specified point with a given velocity.
     *
     * @param hitter the ball that hit the block.
     * @param collisionPoint  the point at which the collision occurred.
     * @param currentVelocity the current velocity of the object before the collision.
     * @return the new velocity expected after the hit.
     */
    @Override
    public Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity) {
        double collisionX = collisionPoint.getX();
        double collisionY = collisionPoint.getY();
        double rectangleWidth = rect.getWidth();
        double rectangleHeight = rect.getHeight();

        if (!rect.isInside(collisionPoint)) {
            return null;
        }

        boolean isLeftEdgeHit = Math.abs(collisionX - rect.getUpperLeft().getX()) < EPSILON;
        boolean isRightEdgeHit = Math.abs(collisionX - (rect.getUpperLeft().getX() + rectangleWidth)) < EPSILON;
        boolean isTopEdgeHit = Math.abs(collisionY - rect.getUpperLeft().getY()) < EPSILON;
        boolean isBottomEdgeHit = Math.abs(collisionY - (rect.getUpperLeft().getY() + rectangleHeight)) < EPSILON;

        double newDx = currentVelocity.getDx();
        double newDy = currentVelocity.getDy();

        // Handle corner collisions by reversing both velocity components
        if ((isLeftEdgeHit && isTopEdgeHit) || (isLeftEdgeHit && isBottomEdgeHit)
                || (isRightEdgeHit && isTopEdgeHit) || (isRightEdgeHit && isBottomEdgeHit)) {
            newDx = -newDx;
            newDy = -newDy;
        } else {
            // Reverse the velocity component based on which edge was hit
            if (isLeftEdgeHit || isRightEdgeHit) {
                newDx = -newDx;
            }
            if (isTopEdgeHit || isBottomEdgeHit) {
                newDy = -newDy;
            }
        }
        this.notifyHit(hitter);
        return new Velocity(newDx, newDy);
    }

    /**
     * Draws the block on the given DrawSurface.
     *
     * @param d the DrawSurface on which to draw the block.
     */
    @Override
    public void drawOn(DrawSurface d) {
        int x = (int) rect.getUpperLeft().getX();
        int y = (int) rect.getUpperLeft().getY();
        int height = (int) rect.getHeight();
        int width = (int) rect.getWidth();
        Color color = this.getCollisionRectangle().getColor();
        d.setColor(color);
        d.fillRectangle(x, y, width, height);
        d.setColor(Color.black);
        d.drawRectangle(x, y, width, height);
    }

    /**
     * Notifies the block that time has passed.
     */
    @Override
    public void timePassed() {
        // Currently no action needed on time passed
    }

    /**
     * Adds the block to the game, making it both a collidable and a sprite.
     *
     * @param game the game to which the block should be added.
     */
    public void addToGame(Game game) {
        game.addCollidable(this);
        game.addSprite(this);
    }

    /**
     * Removes the block from the game, removing it as both a collidable and a sprite.
     *
     * @param game the game from which the block should be removed.
     */
    public void removeFromGame(Game game) {
        game.removeCollidable(this);
        game.removeSprite(this);
    }

    /**
     * Checks if the ball's color matches the block's color.
     *
     * @param ball the ball to check the color of.
     * @return true if the ball's color matches the block's color, false otherwise.
     */
    public boolean ballColorMatch(Ball ball) {
        return ball.getColor().equals(this.getCollisionRectangle().getColor());
    }

    /**
     * Adds a hit listener to the block.
     *
     * @param hl the hit listener to add.
     */
    @Override
    public void addHitListener(HitListener hl) {
        hitListeners.add(hl);
    }

    /**
     * Removes a hit listener from the block.
     *
     * @param hl the hit listener to remove.
     */
    @Override
    public void removeHitListener(HitListener hl) {
        hitListeners.remove(hl);
    }

    /**
     * Notifies all hit listeners that a hit event has occurred.
     *
     * @param hitter the ball that hit the block.
     */
    private void notifyHit(Ball hitter) {
        List<HitListener> listeners = new ArrayList<>(this.hitListeners);
        for (HitListener hl : listeners) {
            hl.hitEvent(this, hitter);
        }
    }
}
