package objects;

import java.awt.*;

/**
 * A rigid body with a circular shape.
 */
public class CircleBody extends RigidBody {
    final double radius;

    /**
     * Creates a new CircleBody.
     *
     * @param mass     The mass of the circle.
     * @param position The initial position of the circle.
     * @param velocity The initial velocity of the circle.
     * @param radius   The radius of the circle.
     * @param isStatic Whether the circle is static.
     */
    public CircleBody(double mass, Vector2 position, Vector2 velocity, double radius, boolean isStatic) {
        super(mass, position, velocity, isStatic);
        this.type = Type.CIRCLE;
        this.radius = radius;
        this.inertia = (Math.PI * Math.pow(radius, 4)) / 4f;

        if (isStatic)
            this.inertiaInverse = 0f;
        else
            this.inertiaInverse = 1f / this.inertia;
    }

    /**
     * Draws the circle on the screen.
     *
     * @param g The graphics context.
     */
    public void draw(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval((int) (position.x - radius), (int) (position.y - radius), (int) (radius * 2f), (int) (radius * 2f));
        g.drawOval((int) (position.x - radius), (int) (position.y - radius), (int) (radius * 2f), (int) (radius * 2f));
    }

    /**
     * Checks for and resolves collisions with other rigid bodies.
     *
     * @param b The other rigid body.
     * @param g The graphics context (not used).
     */
    public void checkAndResolveCollision(RigidBody b, Graphics g) {
        if (b.type == Type.CIRCLE) {
            CollisionUtils.checkResolve(this, (CircleBody) b);
        } else if (b.type == Type.POLYGON) {
            CollisionUtils.checkResolve(this, (PolygonBody) b);
        }
    }

    @Override
    public boolean contains(Vector2 point) {
        return Vector2Utils.distance(position, point) <= radius;
    }
}
