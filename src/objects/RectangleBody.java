package objects;

import java.awt.*;

/**
 * A rigid body with a rectangular shape.
 */
public class RectangleBody extends PolygonBody {

    double width, height;

    /**
     * Creates a new RectangleBody.
     *
     * @param mass     The mass of the rectangle.
     * @param position The initial position of the rectangle.
     * @param velocity The initial velocity of the rectangle.
     * @param width    The width of the rectangle.
     * @param height   The height of the rectangle.
     * @param isStatic Whether the rectangle is static.
     */
    public RectangleBody(double mass, Vector2 position, Vector2 velocity, double width, double height, boolean isStatic) {
        super(mass, position, velocity, isStatic);
        this.width = width;
        this.height = height;
        calculateVertices(width, height);
        double b = Math.min(width, height), h = Math.max(width, height);
        this.inertia = (b * Math.pow(h, 3)) / 12;

        if (isStatic)
            this.inertiaInverse = 0f;
        else
            this.inertiaInverse = 1f / this.inertia;
    }

    /**
     * Creates a new RectangleBody with an initial rotation.
     *
     * @param mass            The mass of the rectangle.
     * @param position        The initial position of the rectangle.
     * @param velocity        The initial velocity of the rectangle.
     * @param width           The width of the rectangle.
     * @param height          The height of the rectangle.
     * @param isStatic        Whether the rectangle is static.
     * @param initialRotation The initial rotation of the rectangle in radians.
     */
    public RectangleBody(double mass, Vector2 position, Vector2 velocity, double width, double height, boolean isStatic, double initialRotation) {
        super(mass, position, velocity, isStatic);
        this.width = width;
        this.height = height;
        calculateVertices(width, height);
        double b = Math.min(width, height), h = Math.max(width, height);
        this.inertia = (b * Math.pow(h, 3)) / 12;

        if (isStatic)
            this.inertiaInverse = 0f;
        else
            this.inertiaInverse = 1f / this.inertia;

        this.rotateVertices(initialRotation);
    }

    private void calculateVertices(double width, double height) {
        double l = -width / 2f, r = l + width, t = -height / 2f, b = t + height;
        vertices = new Vector2[]{new Vector2(l, t), new Vector2(r, t), new Vector2(r, b), new Vector2(l, b)};
    }

    /**
     * Checks for and resolves collisions with other rigid bodies.
     *
     * @param b The other rigid body.
     * @param g The graphics context (not used).
     */
    public void checkAndResolveCollision(RigidBody b, Graphics g) {
        if (b.type == Type.POLYGON) {
            CollisionUtils.checkResolve(this, (PolygonBody) b);
        } else if (b.type == Type.CIRCLE) {
            CollisionUtils.checkResolve((CircleBody) b, this);
        }
    }

    /**
     * Draws the rectangle on the screen.
     *
     * @param g The graphics context.
     */
    public void draw(Graphics g) {
        g.setColor(Color.RED);
        int nP = vertices.length;
        int[] xP = new int[nP], yP = new int[nP];

        for (int i = 0; i < nP; i++) {
            Vector2 vertex = Vector2Utils.add(vertices[i], position);
            xP[i] = (int) vertex.x;
            yP[i] = (int) vertex.y;
        }
        g.fillPolygon(xP, yP, nP);
        g.drawPolygon(xP, yP, nP);
    }

    @Override
    public boolean contains(Vector2 point) {
        // Transform the point into the rectangle's local space
        Vector2 localPoint = Vector2Utils.subtract(point, position);

        // Rotate the point back by the rectangle's angle
        double cosa = Math.cos(-angle);
        double sina = Math.sin(-angle);
        double rotatedX = localPoint.x * cosa - localPoint.y * sina;
        double rotatedY = localPoint.x * sina + localPoint.y * cosa;

        // Perform an axis-aligned bounding box check
        return rotatedX >= -width / 2 && rotatedX <= width / 2 &&
                rotatedY >= -height / 2 && rotatedY <= height / 2;
    }

    @Override
    public Vector2[] getAxes() {
        Vector2[] axes = new Vector2[2];
        Vector2 edge1 = Vector2Utils.subtract(vertices[1], vertices[0]);
        axes[0] = new Vector2(-edge1.y, edge1.x);
        Vector2 edge2 = Vector2Utils.subtract(vertices[1], vertices[2]);
        axes[1] = new Vector2(-edge2.y, edge2.x);
        return axes;
    }
}
