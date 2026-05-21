package GameObjects;
/**
 * The Velocity class specifies the change in position on the `x` and `y` axes.
 */
public class Velocity {
    private double dx;
    private double dy;

    /**
     * Constructs a Velocity object with the specified change in position.
     *
     * @param dx The change in position along the x-axis.
     * @param dy The change in position along the y-axis.
     */
    public Velocity(double dx, double dy) {
        this.dx = dx;
        this.dy = dy;
    }

    /**
     * Gets the change in position along the x-axis.
     *
     * @return The change in position along the x-axis.
     */
    public double getDx() {
        return dx;
    }

    /**
     * Gets the change in position along the y-axis.
     *
     * @return The change in position along the y-axis.
     */
    public double getDy() {
        return dy;
    }

    /**
     * Gets the angle of the velocity in degrees.
     *
     * @return The angle of the velocity in degrees.
     */
    public double getAngle() {
        return Math.atan2(dy, dx) * 180 / Math.PI;
    }

    /**
     * Gets the speed of the velocity.
     *
     * @return The speed of the velocity.
     */
    public double getSpeed() {
        return Math.sqrt(dx * dx + dy * dy);
    }

    /**
     * Takes a point with position (x, y) and returns a new point with position (x + dx, y + dy).
     *
     * @param p The original point.
     * @return A new point with updated position.
     */
    public Point applyToPoint(Point p) {
        double newX = this.dx + p.getX();
        double newY = this.dy + p.getY();
        return new Point(newX, newY);
    }

    /**
     * Creates a Velocity object from an angle and speed.
     *
     * @param angle The angle of movement in degrees.
     * @param speed The speed of movement.
     * @return A Velocity object with calculated dx and dy.
     */
    public static Velocity fromAngleAndSpeed(double angle, double speed) {
        // Convert the angle to radians
        double angleRadians = Math.toRadians(angle);

        // Calculate dx and dy using trigonometric functions
        double dx = speed * Math.cos(angleRadians);
        double dy = speed * Math.sin(angleRadians);

        return new Velocity(dx, dy);
    }

    /**
     * Reverses the x-component of the velocity.
     */
    public void changeVelocityX() {
        this.dx = -this.dx;
    }

    /**
     * Reverses the y-component of the velocity.
     */
    public void changeVelocityY() {
        this.dy = -this.dy;
    }

    /**
     * Reverses both components of the velocity.
     */
    public void reverseVelocity() {
        this.dx = -this.dx;
        this.dy = -this.dy;
    }
}

