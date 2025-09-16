package objects;

/**
 * An abstract class representing a rigid body in the physics simulation.
 */
public abstract class RigidBody implements GraphicObject, Collidable {
    double mass;
    double massInverse;
    double inertia;
    double inertiaInverse;
    Vector2 position;
    Vector2 velocity;
    double angularVelocity;
    Type type;
    boolean isStatic;
    Vector2[] vertices;
    double restitution = 0.8;
    double angle = 0;

    /**
     * Creates a new RigidBody.
     *
     * @param mass     The mass of the body.
     * @param position The initial position of the body.
     * @param velocity The initial velocity of the body.
     * @param type     The type of the body (e.g., CIRCLE, POLYGON).
     * @param isStatic Whether the body is static (i.e., cannot move).
     */
    public RigidBody(double mass, Vector2 position, Vector2 velocity, boolean isStatic) {
        this.mass = mass;
        this.position = position;
        this.velocity = velocity;
        this.isStatic = isStatic;

        if (isStatic)
            massInverse = 0f;
        else
            massInverse = 1f / mass;
    }

    /**
     * Moves the rigid body based on the given time interval and gravity.
     *
     * @param frameInterval The time interval.
     * @param gravity       The gravity vector.
     */
    public void move(double frameInterval, Vector2 gravity) {
        if (!isStatic) {
            Vector2 correctedg = Vector2Utils.multiply(gravity, frameInterval);
            velocity = Vector2Utils.add(velocity, correctedg);
            position = Vector2Utils.add(position, Vector2Utils.multiply(velocity, frameInterval));
            if (angularVelocity != 0 && type == Type.POLYGON) {
                rotateVertices(angularVelocity * frameInterval);
            }
        }
    }

    /**
     * Rotates the vertices of the rigid body by the given angle.
     *
     * @param angle The angle to rotate by.
     */
    void rotateVertices(double angle) {
        this.angle += angle;
//        x = x*cosa - y*sina
//        y = x*sina + y*cosa
        double cosa = Math.cos(angle);
        double sina = Math.sin(angle);
        for (int i = 0; i < vertices.length; i++) {
            Vector2 vertex = vertices[i];
            double x = vertex.x * cosa - vertex.y * sina;
            double y = vertex.x * sina + vertex.y * cosa;

            vertices[i] = new Vector2(x, y);
        }
    }

    /**
     * Moves the rigid body by the given displacement vector.
     *
     * @param dPosition The displacement vector.
     */
    public void move(Vector2 dPosition) {
        position = Vector2Utils.add(position, dPosition);
    }

    /**
     * Moves the rigid body to the given position.
     *
     * @param newPosition The new position.
     */
    public void moveTo(Vector2 newPosition) {
        position = newPosition;
    }

    /**
     * Accelerates the rigid body by the given velocity vector.
     *
     * @param dVelocity The velocity vector to add.
     */
    public void accelerate(Vector2 dVelocity) {
        velocity = Vector2Utils.add(velocity, dVelocity);
    }

    /**
     * Accelerates the angular velocity of the rigid body.
     *
     * @param dVelocity The angular velocity to add.
     */
    public void accelerateAngular(double dVelocity) {
        if (!isStatic)
            angularVelocity += dVelocity;
    }

    /**
     * Checks if a point is inside the rigid body.
     *
     * @param point The point to check.
     * @return True if the point is inside the body, false otherwise.
     */
    public abstract boolean contains(Vector2 point);
}
