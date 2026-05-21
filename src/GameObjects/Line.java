package GameObjects;
import java.util.List;
/**
 * The Line class represents a line segment defined by two endpoints.
 * It includes methods to calculate length, middle point, slope, intersection, and other properties of the line.
 */
public class Line {
    private final Point start;
    private final Point end;
    private static final double EPSILON = 1e-8;

    /**
     * Constructs a Line object with two given points.
     *
     * @param start The start point of the line.
     * @param end   The end point of the line.
     */
    public Line(Point start, Point end) {
        this.start = new Point(start.getX(), start.getY());
        this.end = new Point(end.getX(), end.getY());
    }

    /**
     * Constructs a Line object with coordinates of two points.
     *
     * @param x1 The x-coordinate of the start point.
     * @param y1 The y-coordinate of the start point.
     * @param x2 The x-coordinate of the end point.
     * @param y2 The y-coordinate of the end point.
     */
    public Line(double x1, double y1, double x2, double y2) {
        this.start = new Point(x1, y1);
        this.end = new Point(x2, y2);
    }

    /**
     * Returns the length of the line.
     *
     * @return The length of the line.
     */
    public double length() {
        return this.end.distance(this.start);
    }

    /**
     * Returns the middle point of the line.
     *
     * @return The middle point of the line.
     */
    public Point middle() {
        double midX = (this.end.getX() + this.start.getX()) / 2;
        double midY = (this.end.getY() + this.start.getY()) / 2;
        return new Point(midX, midY);
    }

    /**
     * Returns the start point of the line.
     *
     * @return The start point of the line.
     */
    public Point start() {
        return this.start;
    }

    /**
     * Returns the end point of the line.
     *
     * @return The end point of the line.
     */
    public Point end() {
        return this.end;
    }

    /**
     * Returns the slope of the line.
     *
     * @return The slope of the line.
     */
    public double getSlope() {
        double x1 = this.start.getX();
        double y1 = this.start.getY();
        double x2 = this.end.getX();
        double y2 = this.end.getY();

        if (Math.abs(x2 - x1) < EPSILON) {
            return Double.POSITIVE_INFINITY;
        }
        return (y2 - y1) / (x2 - x1);
    }

    /**
     * Checks if a point is on the line segment.
     *
     * @param point The point to check.
     * @return True if the point is on the line segment, false otherwise.
     */
    public boolean isPointOnSegment(Point point) {
        double minX = Math.min(start.getX(), end.getX()) - EPSILON;
        double maxX = Math.max(start.getX(), end.getX()) + EPSILON;
        double minY = Math.min(start.getY(), end.getY()) - EPSILON;
        double maxY = Math.max(start.getY(), end.getY()) + EPSILON;

        return point.getX() >= minX && point.getX() <= maxX
                && point.getY() >= minY && point.getY() <= maxY;
    }

    /**
     * Finds the intersection point with another line.
     *
     * @param other The other line to check for intersection.
     * @return The intersection point if one exists, null otherwise.
     */
    public Point intersectionWith(Line other) {
        // Extract coordinates of the start and end points of both lines
        double x1 = start.getX();
        double y1 = start.getY();
        double x2 = end.getX();
        double y2 = end.getY();
        double x3 = other.start().getX();
        double y3 = other.start().getY();
        double x4 = other.end().getX();
        double y4 = other.end().getY();

        // Check if the lines share a common endpoint
        if ((x1 == x3 || x1 == x4) && (y1 == y3 || y1 == y4)) {
            return new Point(x1, y1);
        }
        if ((x2 == x3 || x2 == x4) && (y2 == y3 || y2 == y4)) {
            return new Point(x2, y2);
        }

        // Calculate the direction vectors of the lines
        double dx1 = x2 - x1;
        double dy1 = y2 - y1;
        double dx2 = x4 - x3;
        double dy2 = y4 - y3;

        // Calculate the determinant
        double det = dx1 * dy2 - dy1 * dx2;

        // If the determinant is near zero, the lines are parallel and do not intersect
        if (Math.abs(det) < EPSILON) {
            return null;
        }

        // Calculate the parameters for the line equations
        double t1 = ((x3 - x1) * dy2 - (y3 - y1) * dx2) / det;
        double t2 = ((x3 - x1) * dy1 - (y3 - y1) * dx1) / det;

        // Check if the intersection point lies within both line segments
        if (t1 >= 0 && t1 <= 1 && t2 >= 0 && t2 <= 1) {
            double x = x1 + t1 * dx1;
            double y = y1 + t1 * dy1;
            return new Point(x, y);
        }

        // If the intersection point does not lie within both segments, return null
        return null;
    }

    /**
     * Checks if two lines intersect.
     *
     * @param other The other line to check for intersection.
     * @return True if the lines intersect, false otherwise.
     */
    public boolean isIntersecting(Line other) {
        Point p = intersectionWith(other);
        return p != null;
    }

    /**
     * Checks if two lines are equal.
     *
     * @param other The other line to compare with.
     * @return True if the lines are equal, false otherwise.
     */
    public boolean equals(Line other) {
        return this.start.equals(other.start) && this.end.equals(other.end)
                || (this.start.equals(other.end) && this.end.equals(other.start));
    }

    /**
     * Finds the closest intersection point with a rectangle from the start of the line.
     *
     * @param rect The rectangle to check for intersections.
     * @return The closest intersection point if one exists, null otherwise.
     */
    public Point findClosestIntersection(Rectangle rect) {
        List<Point> intersectionPoints = rect.intersectionPoints(this);

        if (intersectionPoints.isEmpty()) {
            return null;
        }

        Point closestPoint = null;
        double shortestDistance = Double.MAX_VALUE;

        for (Point point : intersectionPoints) {
            double currentDistance = point.distance(this.start);
            if (currentDistance < shortestDistance) {
                shortestDistance = currentDistance;
                closestPoint = point;
            }
        }

        return closestPoint;
    }
}
