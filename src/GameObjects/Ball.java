package GameObjects;

import biuoop.DrawSurface;
import java.awt.Color;

import GameSettings.GameEnvironment;
import GameSettings.Game;

/**
 * The Ball class represents a ball with a center point, radius, color, and velocity.
 * The ball can move within a defined screen size and handle collisions with the screen borders
 * and rectangular obstacles.
 */
public class Ball implements Sprite {
    private Point center;
    private final double radius;
    private Color color;
    private Velocity velocity = new Velocity(0, 0);
    private final GameEnvironment gameEnvironment;

    /**
     * Constructor to initialize the ball with a center point, radius, color, and game environment.
     *
     * @param point The center point of the ball.
     * @param r The radius of the ball.
     * @param color The color of the ball.
     * @param gameEnvironment The game environment in which the ball exists.
     */
    public Ball(Point point, double r, Color color, GameEnvironment gameEnvironment) {
        this.center = point;
        this.radius = r;
        this.color = color;
        this.gameEnvironment = gameEnvironment;
    }

    /**
     * Sets the color of the ball.
     *
     * @param color The color to set for the ball.
     */
    public void setColor(Color color) {
        this.color = color;
    }

    /**
     * Gets the x-coordinate of the ball's center.
     *
     * @return The x-coordinate of the ball's center.
     */
    public int getX() {
        return (int) this.center.getX();
    }

    /**
     * Gets the y-coordinate of the ball's center.
     *
     * @return The y-coordinate of the ball's center.
     */
    public int getY() {
        return (int) this.center.getY();
    }

    /**
     * Draws the ball on the given DrawSurface.
     *
     * @param surface The DrawSurface to draw the ball on.
     */
    @Override
    public void drawOn(DrawSurface surface) {
        surface.setColor(this.color);
        surface.fillCircle(this.getX(), this.getY(), (int) this.radius);
    }

    /**
     * Gets the velocity of the ball.
     *
     * @return The velocity of the ball.
     */
    public Velocity getVelocity() {
        return velocity;
    }

    /**
     * Gets the radius of the ball.
     *
     * @return The radius of the ball.
     */
    public double getRadius() {
        return radius;
    }

    /**
     * Gets the color of the ball.
     *
     * @return The color of the ball.
     */
    public Color getColor() {
        return color;
    }

    /**
     * Gets the center point of the ball.
     *
     * @return The center point of the ball.
     */
    public Point getCenter() {
        return center;
    }

    /**
     * Sets the velocity of the ball.
     *
     * @param v The velocity to set for the ball.
     */
    public void setVelocity(Velocity v) {
        this.velocity = v;
    }

    /**
     * Sets the velocity of the ball.
     *
     * @param dx The change in x-coordinate.
     * @param dy The change in y-coordinate.
     */
    public void setVelocity(double dx, double dy) {
        this.velocity = new Velocity(dx, dy);
    }

    /**
     * Moves the ball one step, considering collisions with collidable objects.
     */
    public void moveOneStep() {
        // calculate the ball's trajectory
        Line trajectory = new Line(this.center, this.velocity.applyToPoint(this.center));
        // check if the trajectory collides with any collidable objects
        CollisionInfo collisionInfo = gameEnvironment.getClosestCollision(trajectory);
        if (collisionInfo != null) {
            // there was a collision - update the velocity
            Velocity v1 = collisionInfo.collisionObject().hit(this, collisionInfo.collisionPoint(), this.velocity);
            if (v1 == null) {
                this.velocity.reverseVelocity();
                v1 = this.velocity;
                this.center = v1.applyToPoint(this.center);
            }
            this.velocity = v1;
        }
        // update the ball's position
        this.center = this.velocity.applyToPoint(this.center);
    }

    /**
     * Notifies the ball that time has passed.
     */
    @Override
    public void timePassed() {
        moveOneStep();
    }

    /**
     * Adds the ball to the game.
     *
     * @param game The game to which the ball should be added.
     */
    public void addToGame(Game game) {
        game.addSprite(this);
    }

    /**
     * Removes the ball from the game.
     *
     * @param game The game from which the ball should be removed.
     */
    public void removeFromGame(Game game) {
        game.removeSprite(this);
    }
}
