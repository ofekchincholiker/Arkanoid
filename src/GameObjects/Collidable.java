package GameObjects;

/**
 * The Collidable interface represents objects that can be collided with in the game.
 */
public interface Collidable {

    /**
     * Returns the "collision shape" of the object.
     *
     * @return the Rectangle representing the collision area of the object.
     */
    Rectangle getCollisionRectangle();

    /**
     * Notifies the object that a collision occurred at a specific point with a given velocity.
     *
     * @param hitter the ball that hit the object.
     * @param collisionPoint the point at which the collision occurred.
     * @param currentVelocity the current velocity of the object before the collision.
     * @return the new velocity expected after the hit, based on the force the object inflicted.
     */
    Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity);
}
