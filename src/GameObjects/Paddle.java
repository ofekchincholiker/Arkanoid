package GameObjects;

import biuoop.DrawSurface;
import biuoop.KeyboardSensor;
import java.awt.Color;
import GameSettings.Game;

/**
 * The Paddle class represents the paddle in the game, which can move left and right.
 * It implements both the Sprite and Collidable interfaces.
 */
public class Paddle implements Sprite, Collidable {
    private final KeyboardSensor keyboard;
    private Rectangle paddleRectangle;
    private final int speed;
    private static final int NUM_REGIONS = 5;

    /**
     * Constructs a Paddle object with the specified properties.
     *
     * @param upperLeft The upper-left point of the paddle.
     * @param width     The width of the paddle.
     * @param height    The height of the paddle.
     * @param color     The color of the paddle.
     * @param keyboard  The keyboard sensor for detecting user input.
     */
    public Paddle(Point upperLeft, double width, double height, Color color, KeyboardSensor keyboard) {
        this.paddleRectangle = new Rectangle(upperLeft, width, height, color);
        this.keyboard = keyboard;
        this.speed = 4;
    }

    /**
     * Moves the paddle to the left, wrapping around the screen if necessary.
     */
    public void moveLeft() {
        double newX = this.paddleRectangle.getUpperLeft().getX() - this.speed;

        // Wrap around the screen boundaries
        if (newX < 30) {
            newX = 770 - this.paddleRectangle.getWidth(); // Move to the right edge
        }

        // Create a new rectangle with the updated x-coordinate
        this.paddleRectangle = new Rectangle(new Point(newX, this.paddleRectangle.getUpperLeft().getY()),
                this.paddleRectangle.getWidth(), this.paddleRectangle.getHeight(),
                this.getCollisionRectangle().getColor());
    }

    /**
     * Moves the paddle to the right, wrapping around the screen if necessary.
     */
    public void moveRight() {
        double newX = this.paddleRectangle.getUpperLeft().getX() + this.speed;

        // Wrap around the screen boundaries
        if (newX + this.paddleRectangle.getWidth() > 770) {
            newX = 30; // Move to the left edge
        }

        // Create a new rectangle with the updated x-coordinate
        this.paddleRectangle = new Rectangle(new Point(newX, this.paddleRectangle.getUpperLeft().getY()),
                this.paddleRectangle.getWidth(), this.paddleRectangle.getHeight(),
                this.getCollisionRectangle().getColor());
    }

    /**
     * Updates the state of the paddle, moving it left or right based on user input.
     */
    @Override
    public void timePassed() {
        if (keyboard.isPressed(KeyboardSensor.LEFT_KEY)) {
            moveLeft();
        }
        if (keyboard.isPressed(KeyboardSensor.RIGHT_KEY)) {
            moveRight();
        }
    }

    /**
     * Draws the paddle on the given DrawSurface.
     *
     * @param d The DrawSurface on which to draw the paddle.
     */
    @Override
    public void drawOn(DrawSurface d) {
        d.setColor(this.getCollisionRectangle().getColor());
        d.fillRectangle((int) this.paddleRectangle.getUpperLeft().getX(),
                (int) this.paddleRectangle.getUpperLeft().getY(),
                (int) this.paddleRectangle.getWidth(),
                (int) this.paddleRectangle.getHeight());
        d.setColor(Color.black);
        d.drawRectangle((int) this.paddleRectangle.getUpperLeft().getX(),
                (int) this.paddleRectangle.getUpperLeft().getY(),
                (int) this.paddleRectangle.getWidth(),
                (int) this.paddleRectangle.getHeight());
    }

    /**
     * Returns the collision rectangle of the paddle.
     *
     * @return The rectangle representing the paddle's collision area.
     */
    @Override
    public Rectangle getCollisionRectangle() {
        return this.paddleRectangle;
    }

    /**
     * Notifies the paddle that a collision occurred at the specified point with a given velocity.
     *
     * @param collisionPoint The point at which the collision occurred.
     * @param currentVelocity The current velocity of the object before the collision.
     * @return The new velocity expected after the hit.
     */
    @Override
    public Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity) {
        double regionWidth = this.paddleRectangle.getWidth() / NUM_REGIONS;
        double regionLeftX = this.paddleRectangle.getUpperLeft().getX();
        double ballSpeed = currentVelocity.getSpeed();
        double ballAngle;

        // Calculate which region the collision point is in
        int region = (int) ((collisionPoint.getX() - regionLeftX) / regionWidth) + 1;

        // Calculate the new velocity based on the region
        switch (region) {
            case 1:
                ballAngle = 210;
                break;
            case 2:
                ballAngle = 240;
                break;
            case 3:
                return new Velocity(currentVelocity.getDx(), -(currentVelocity.getDy()));
            case 4:
                ballAngle = 300;
                break;
            case 5:
                ballAngle = 330;
                break;
            default:
                ballAngle = currentVelocity.getAngle();
        }

        // Create a new velocity with the same speed as the original, but with the updated angle
        return Velocity.fromAngleAndSpeed(ballAngle, ballSpeed);
    }

    /**
     * Adds the paddle to the game, making it both a collidable and a sprite.
     *
     * @param game The game to which the paddle should be added.
     */
    public void addToGame(Game game) {
        game.addCollidable(this);
        game.addSprite(this);
    }
}
