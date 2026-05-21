package GameObjects;

/**
 * The CollisionInfo class holds information about a collision, including
 * the point of collision and the collidable object involved.
 */
public class CollisionInfo {
    private final Point collisionPoint;
    private final Collidable collidable;

    /**
     * Constructor to initialize the collision information with a point and a collidable object.
     *
     * @param collisionPoint the point at which the collision occurred.
     * @param collidable     the collidable object involved in the collision.
     */
    public CollisionInfo(Point collisionPoint, Collidable collidable) {
        this.collisionPoint = collisionPoint;
        this.collidable = collidable;
    }

    /**
     * Returns the point at which the collision occurred.
     *
     * @return the collision point.
     */
    public Point collisionPoint() {
        return this.collisionPoint;
    }

    /**
     * Returns the collidable object involved in the collision.
     *
     * @return the collidable object.
     */
    public Collidable collisionObject() {
        return this.collidable;
    }
}
