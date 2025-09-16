package objects;

/**
 * An abstract class representing a polygon rigid body.
 */
public abstract class PolygonBody extends RigidBody {
    /**
     * Creates a new PolygonBody.
     *
     * @param mass     The mass of the body.
     * @param position The initial position of the body.
     * @param velocity The initial velocity of the body.
     * @param isStatic Whether the body is static (i.e., cannot move).
     */
    public PolygonBody(double mass, Vector2 position, Vector2 velocity, boolean isStatic) {
        super(mass, position, velocity, isStatic);
        this.type = Type.POLYGON;
    }

    /**
     * Returns the axes of the polygon to test for separation.
     *
     * @return The axes to test.
     */
    public abstract Vector2[] getAxes();
}
