package GameObjects;
/**
 * The Point class represents a point in a 2D space.
 * It includes methods to calculate distance to another point,
 * check equality with another point, and access the x and y coordinates.
 */
public class Point {
    private final double x;
    private final double y;
    private static final double EPSILON = 1e-8;

    /**
     * Constructs a Point object with given x and y coordinates.
     *
     * @param x The x-coordinate of the point.
     * @param y The y-coordinate of the point.
     */
    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Calculates the distance between this point and another point.
     *
     * @param other The other point to calculate the distance to.
     * @return The distance between this point and the other point, or -1 if the other point is null.
     */
    public double distance(Point other) {
        if (other == null) {
            return -1;
        }
        double dx = this.x - other.x;
        double dy = this.y - other.y;
        return Math.sqrt((dx * dx) + (dy * dy));
    }

    /**
     * Checks if this point is equal to another point.
     *
     * @param other The other point to compare with.
     * @return True if the points are equal, false otherwise.
     */
    public boolean equals(Point other) {
        if (other == null) {
            return false;
        }
        return Math.abs(this.x - other.x) < EPSILON && Math.abs(this.y - other.y) < EPSILON;
    }

    /**
     * Returns the x-coordinate of this point.
     *
     * @return The x-coordinate of this point.
     */
    public double getX() {
        return this.x;
    }

    /**
     * Returns the y-coordinate of this point.
     *
     * @return The y-coordinate of this point.
     */
    public double getY() {
        return this.y;
    }
}