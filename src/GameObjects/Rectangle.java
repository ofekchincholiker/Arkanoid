package GameObjects;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;


/**
 * The Rectangle class represents a rectangle defined by its upper-left point, width, height, and color.
 * It includes methods to check for intersections with lines, and determine if a point is inside the rectangle.
 */
public class Rectangle {
    private final Point upperLeft;
    private final double width;
    private final double height;
    private Color color;
    public static final double EPSILON = 1e-8;

    /**
     * Creates a new rectangle with the specified upper-left point, width, and height.
     *
     * @param upperLeft the upper-left point of the rectangle.
     * @param width     the width of the rectangle.
     * @param height    the height of the rectangle.
     */
    public Rectangle(Point upperLeft, double width, double height) {
        this.upperLeft = upperLeft;
        this.width = width;
        this.height = height;
        this.color = Color.BLACK;
    }

    /**
     * Creates a new rectangle with the specified upper-left point, width, height, and color.
     *
     * @param upperLeft the upper-left point of the rectangle.
     * @param width     the width of the rectangle.
     * @param height    the height of the rectangle.
     * @param color     the color of the rectangle.
     */
    public Rectangle(Point upperLeft, double width, double height, Color color) {
        this.upperLeft = upperLeft;
        this.width = width;
        this.height = height;
        this.color = color;
    }

    /**
     * Returns the width of the rectangle.
     *
     * @return the width of the rectangle.
     */
    public double getWidth() {
        return this.width;
    }

    /**
     * Returns the height of the rectangle.
     *
     * @return the height of the rectangle.
     */
    public double getHeight() {
        return this.height;
    }

    /**
     * Returns the upper-left point of the rectangle.
     *
     * @return the upper-left point of the rectangle.
     */
    public Point getUpperLeft() {
        return this.upperLeft;
    }

    /**
     * Sets the color of the rectangle.
     *
     * @param color the new color of the rectangle.
     */
    public void setColor(Color color) {
        this.color = color;
    }

    /**
     * Returns the color of the rectangle.
     *
     * @return the color of the rectangle.
     */
    public Color getColor() {
        return this.color;
    }

    /**
     * Returns a (possibly empty) list of intersection points with the specified line.
     *
     * @param line the line to check for intersection with the rectangle.
     * @return a list of intersection points with the specified line.
     */
    public List<Point> intersectionPoints(Line line) {
        List<Point> intersectionPoints = new ArrayList<>();

        // Get the lines that make up the rectangle's edges
        Line top = new Line(this.upperLeft.getX(), this.upperLeft.getY(),
                this.upperLeft.getX() + this.width, this.upperLeft.getY());
        Line left = new Line(this.upperLeft.getX(), this.upperLeft.getY(),
                this.upperLeft.getX(), this.upperLeft.getY() + this.height);
        Line right = new Line(this.upperLeft.getX() + this.width, this.upperLeft.getY(),
                this.upperLeft.getX() + this.width, this.upperLeft.getY() + this.height);
        Line bottom = new Line(this.upperLeft.getX(), this.upperLeft.getY() + this.height,
                this.upperLeft.getX() + this.width, this.upperLeft.getY() + this.height);

        // Check for intersection with each of the rectangle's edges
        if (line.isIntersecting(top)) {
            intersectionPoints.add(line.intersectionWith(top));
        }
        if (line.isIntersecting(left)) {
            intersectionPoints.add(line.intersectionWith(left));
        }
        if (line.isIntersecting(right)) {
            intersectionPoints.add(line.intersectionWith(right));
        }
        if (line.isIntersecting(bottom)) {
            intersectionPoints.add(line.intersectionWith(bottom));
        }

        return intersectionPoints;
    }

    /**
     * Checks if a point is inside the rectangle.
     *
     * @param point the point to check.
     * @return true if the point is inside the rectangle, false otherwise.
     */
    public boolean isInside(Point point) {
        double x = point.getX();
        double y = point.getY();
        double rectX = this.upperLeft.getX();
        double rectY = this.upperLeft.getY();

        return (x >= rectX - EPSILON) && (x <= rectX + this.width + EPSILON)
                && (y >= rectY - EPSILON) && (y <= rectY + this.height + EPSILON);
    }
}