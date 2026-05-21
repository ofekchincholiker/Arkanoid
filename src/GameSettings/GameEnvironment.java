package GameSettings;

import GameObjects.Collidable;
import GameObjects.CollisionInfo;
import GameObjects.Line;
import GameObjects.Rectangle;
import GameObjects.Point;

import java.util.ArrayList;
import java.util.List;

/**
 * The GameEnvironment class holds all the Collidable objects in the game and manages their interactions.
 */
public class GameEnvironment {
    private List<Collidable> collidables;

    /**
     * Constructs a GameEnvironment object with an empty list of collidables.
     */
    public GameEnvironment() {
        this.collidables = new ArrayList<>();
    }

    /**
     * Adds a collidable object to the environment.
     *
     * @param c the collidable object to add.
     */
    public void addCollidable(Collidable c) {
        this.collidables.add(c);
    }

    /**
     * Removes a collidable object from the environment.
     *
     * @param c the collidable object to remove.
     */
    public void removeCollidable(Collidable c) {
        collidables.remove(c);
    }

    /**
     * Finds the closest collision that is going to occur along the trajectory of a moving object.
     *
     * @param trajectory the line representing the trajectory of the moving object.
     * @return the information about the closest collision, or null if no collision is detected.
     */
    public CollisionInfo getClosestCollision(Line trajectory) {
        if (trajectory == null) {
            return null;
        }

        Point closestPoint = null;
        Collidable closestObject = null;
        double closestDistance = Double.POSITIVE_INFINITY;

        for (Collidable c : collidables) {
            Rectangle rect = c.getCollisionRectangle();
            Point intersectionPoint = trajectory.findClosestIntersection(rect);

            if (intersectionPoint != null) {
                double distance = intersectionPoint.distance(trajectory.start());
                if (distance < closestDistance) {
                    closestDistance = distance;
                    closestPoint = intersectionPoint;
                    closestObject = c;
                }
            }
        }

        if (closestObject == null) {
            return null;
        }

        return new CollisionInfo(closestPoint, closestObject);
    }
}
