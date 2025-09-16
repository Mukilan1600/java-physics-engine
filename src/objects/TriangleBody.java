package objects;

import java.awt.*;

/**
 * A rigid body with a triangular shape.
 */
public class TriangleBody extends PolygonBody {

    /**
     * Creates a new TriangleBody.
     *
     * @param mass     The mass of the triangle.
     * @param position The initial position of the triangle.
     * @param velocity The initial velocity of the triangle.
     * @param v1       The first vertex of the triangle, relative to the position.
     * @param v2       The second vertex of the triangle, relative to the position.
     * @param v3       The third vertex of the triangle, relative to the position.
     * @param isStatic Whether the triangle is static.
     */
    public TriangleBody(double mass, Vector2 position, Vector2 velocity, Vector2 v1, Vector2 v2, Vector2 v3, boolean isStatic) {
        super(mass, position, velocity, isStatic);
        this.vertices = new Vector2[]{v1, v2, v3};
        // Inertia calculation for a triangle is more complex, so I'll use a simple approximation for now.
        this.inertia = 1000; // Placeholder
        if (isStatic)
            this.inertiaInverse = 0f;
        else
            this.inertiaInverse = 1f / this.inertia;
    }

    @Override
    public void draw(Graphics g) {
        g.setColor(Color.GREEN);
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
        Vector2 p1 = Vector2Utils.add(vertices[0], position);
        Vector2 p2 = Vector2Utils.add(vertices[1], position);
        Vector2 p3 = Vector2Utils.add(vertices[2], position);

        double s = p1.y * p3.x - p1.x * p3.y + (p3.y - p1.y) * point.x + (p1.x - p3.x) * point.y;
        double t = p1.x * p2.y - p1.y * p2.x + (p1.y - p2.y) * point.x + (p2.x - p1.x) * point.y;

        if ((s < 0) != (t < 0) && s != 0 && t != 0) {
            return false;
        }

        double A = -p2.y * p3.x + p1.y * (p3.x - p2.x) + p1.x * (p2.y - p3.y) + p2.x * p3.y;

        return A < 0 ? (s <= 0 && s + t >= A) : (s >= 0 && s + t <= A);
    }

    @Override
    public void checkAndResolveCollision(RigidBody b, Graphics g) {
        if (b.type == Type.POLYGON) {
            CollisionUtils.checkResolve(this, (PolygonBody) b);
        } else if (b.type == Type.CIRCLE) {
            CollisionUtils.checkResolve((CircleBody) b, this);
        }
    }

    @Override
    public Vector2[] getAxes() {
        Vector2[] axes = new Vector2[3];
        for (int i = 0; i < vertices.length; i++) {
            Vector2 p1 = vertices[i];
            Vector2 p2 = vertices[i + 1 == vertices.length ? 0 : i + 1];
            Vector2 edge = Vector2Utils.subtract(p1, p2);
            axes[i] = new Vector2(-edge.y, edge.x);
        }
        return axes;
    }
}
