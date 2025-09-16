package objects;

import java.awt.*;

/**
 * An interface for objects that can collide with other objects.
 */
public interface Collidable {
    /**
     * Checks for and resolves a collision with another rigid body.
     *
     * @param b The other rigid body.
     * @param g The graphics context.
     */
    void checkAndResolveCollision(RigidBody b, Graphics g);

    /**
     * The type of the collidable object.
     */
    enum Type {
        CIRCLE,
        POLYGON
    }
}
