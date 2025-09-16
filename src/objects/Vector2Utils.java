package objects;

/**
 * A utility class for vector operations.
 */
public class Vector2Utils {
    /**
     * Adds two vectors.
     *
     * @param a The first vector.
     * @param b The second vector.
     * @return The sum of the two vectors.
     */
    public static Vector2 add(Vector2 a, Vector2 b) {
        return new Vector2(a.x + b.x, a.y + b.y);
    }

    /**
     * Subtracts one vector from another.
     *
     * @param a The vector to subtract from.
     * @param b The vector to subtract.
     * @return The difference between the two vectors.
     */
    public static Vector2 subtract(Vector2 a, Vector2 b) {
        return new Vector2(a.x - b.x, a.y - b.y);
    }

    /**
     * Multiplies a vector by a scalar.
     *
     * @param a The vector.
     * @param s The scalar.
     * @return The result of the multiplication.
     */
    public static Vector2 multiply(Vector2 a, double s) {
        return new Vector2(a.x * s, a.y * s);
    }

    /**
     * Divides a vector by a scalar.
     *
     * @param a The vector.
     * @param s The scalar.
     * @return The result of the division.
     */
    public static Vector2 divide(Vector2 a, double s) {
        return new Vector2(a.x / s, a.y / s);
    }

    /**
     * Calculates the dot product of two vectors.
     *
     * @param a The first vector.
     * @param b The second vector.
     * @return The dot product.
     */
    public static double dotProduct(Vector2 a, Vector2 b) {
        return a.x * b.x + a.y * b.y;
    }

    /**
     * Calculates the magnitude of a vector.
     *
     * @param a The vector.
     * @return The magnitude.
     */
    public static double magnitude(Vector2 a) {
        return Math.sqrt(a.x * a.x + a.y * a.y);
    }

    /**
     * Normalizes a vector.
     *
     * @param a The vector to normalize.
     * @return The normalized vector.
     */
    public static Vector2 normalize(Vector2 a) {
        double mag = magnitude(a);
        if (mag == 0) {
            return new Vector2(0, 0);
        }
        return new Vector2(a.x / mag, a.y / mag);
    }

    /**
     * Calculates the distance between two vectors.
     *
     * @param a The first vector.
     * @param b The second vector.
     * @return The distance between the two vectors.
     */
    public static double distance(Vector2 a, Vector2 b) {
        return magnitude(subtract(a, b));
    }
}
