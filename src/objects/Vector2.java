package objects;

/**
 * A 2D vector class.
 */
public class Vector2 {
    public double x, y;

    /**
     * A zero vector.
     */
    public static final Vector2 VECTOR2_ZERO = new Vector2(0, 0);

    /**
     * Creates a new Vector2 with the given x and y components.
     *
     * @param x The x component.
     * @param y The y component.
     */
    public Vector2(double x, double y) {
        this.x = x;
        this.y = y;
    }

    /**
     * @return A string representation of the vector.
     */
    @Override
    public String toString() {
        return String.format("(%.2f, %.2f)", x, y);
    }
}
