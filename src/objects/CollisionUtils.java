package objects;

import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * A utility class for handling collision detection and resolution between rigid bodies.
 */
public class CollisionUtils {

    /**
     * Resolves a collision between two rigid bodies without rotation.
     *
     * @param a            The first rigid body.
     * @param b            The second rigid body.
     * @param normal       The collision normal.
     * @param displacement The penetration depth.
     */
    public static void resolveCollision(RigidBody a, RigidBody b, Vector2 normal, double displacement) {
        double vAB = Vector2Utils.dotProduct(Vector2Utils.subtract(b.velocity, a.velocity), normal);
        if (a.isStatic)
            b.move(Vector2Utils.multiply(normal, displacement));
        else if (b.isStatic)
            a.move(Vector2Utils.multiply(normal, -displacement));
        else {
            a.move(Vector2Utils.multiply(normal, -displacement / 2f));
            b.move(Vector2Utils.multiply(normal, displacement / 2f));
        }
        double e = (a.restitution + b.restitution) / 2.0;
        double j = (vAB * -(1 + e)) / (a.massInverse + b.massInverse);

        Vector2 dVa = Vector2Utils.multiply(normal, -j * a.massInverse);
        Vector2 dVb = Vector2Utils.multiply(normal, j * b.massInverse);

        a.accelerate(dVa);
        b.accelerate(dVb);
    }

    /**
     * Resolves a collision between two rigid bodies with rotation.
     *
     * @param a            The first rigid body.
     * @param b            The second rigid body.
     * @param normal       The collision normal.
     * @param displacement The penetration depth.
     * @param collisionP   The collision point.
     */
    public static void resolveCollision(RigidBody a, RigidBody b, Vector2 normal, double displacement, Vector2 collisionP) {
        Vector2 raT = Vector2Utils.subtract(collisionP, a.position),
                rbT = Vector2Utils.subtract(collisionP, b.position);
        Vector2 ra = new Vector2(-raT.y, raT.x),
                rb = new Vector2(-rbT.y, rbT.x);
        double vAB = Vector2Utils.dotProduct(Vector2Utils.subtract(Vector2Utils.add(b.velocity, Vector2Utils.multiply(rb, b.angularVelocity)), Vector2Utils.add(a.velocity, Vector2Utils.multiply(ra, a.angularVelocity))), normal);
        double e = (a.restitution + b.restitution) / 2.0;

        double ta = Math.pow(Vector2Utils.dotProduct(ra, normal), 2) * a.inertiaInverse,
                tb = Math.pow(Vector2Utils.dotProduct(rb, normal), 2) * b.inertiaInverse;
        double j = (vAB * -(1 + e)) / (a.massInverse + b.massInverse + ta + tb);
        Vector2 jNA = Vector2Utils.multiply(normal, -j), jNB = Vector2Utils.multiply(normal, j);

        Vector2 dVa = Vector2Utils.multiply(normal, -j * a.massInverse),
                dVb = Vector2Utils.multiply(normal, j * b.massInverse);
        double dAa = a.inertiaInverse * Vector2Utils.dotProduct(ra, jNA),
                dAb = b.inertiaInverse * Vector2Utils.dotProduct(rb, jNB);

        if (a.isStatic)
            b.move(Vector2Utils.multiply(normal, displacement));
        else if (b.isStatic)
            a.move(Vector2Utils.multiply(normal, -displacement));
        else {
            a.move(Vector2Utils.multiply(normal, -displacement / 2f));
            b.move(Vector2Utils.multiply(normal, displacement / 2f));
        }

        a.accelerate(dVa);
        a.accelerateAngular(dAa);
        b.accelerate(dVb);
        b.accelerateAngular(dAb);
    }

    /**
     * Checks for and resolves a collision between two circle bodies.
     *
     * @param a The first circle body.
     * @param b The second circle body.
     */
    public static void checkResolve(CircleBody a, CircleBody b) {
        double distanceBetweenC = Vector2Utils.distance(a.position, b.position);
        double radiiSum = a.radius + b.radius;
        if (distanceBetweenC < radiiSum) {
            Vector2 normal = Vector2Utils.normalize(Vector2Utils.subtract(b.position, a.position));
            CollisionUtils.resolveCollision(a, b, normal, radiiSum - distanceBetweenC);
        }
    }

    /**
     * A helper class to store the min and max projection values.
     */
    private static class Projection {
        double min;
        double max;

        Projection(double min, double max) {
            this.min = min;
            this.max = max;
        }
    }

    /**
     * Calculates the projection of a polygon onto an axis.
     *
     * @param body The polygon body.
     * @param axis The axis to project onto.
     * @return The projection of the polygon onto the axis.
     */
    private static Projection project(PolygonBody body, Vector2 axis) {
        double min = Vector2Utils.dotProduct(Vector2Utils.add(body.vertices[0], body.position), axis);
        double max = min;
        for (int i = 1; i < body.vertices.length; i++) {
            double p = Vector2Utils.dotProduct(Vector2Utils.add(body.vertices[i], body.position), axis);
            if (p < min) {
                min = p;
            } else if (p > max) {
                max = p;
            }
        }
        return new Projection(min, max);
    }


    /**
     * Checks for and resolves a collision between two polygon bodies using the Separating Axis Theorem (SAT).
     *
     * @param a The first polygon body.
     * @param b The second polygon body.
     */
    public static void checkResolve(PolygonBody a, PolygonBody b) {
        Vector2[] axesA = a.getAxes();
        Vector2[] axesB = b.getAxes();
        Vector2 minimumNormal = null;
        double overlap = Double.MAX_VALUE;

        for (Vector2 axis : axesA) {
            Projection p1 = project(a, axis);
            Projection p2 = project(b, axis);
            if (p1.max < p2.min || p2.max < p1.min) {
                return; // Separating axis found
            } else {
                double o = Math.min(p1.max, p2.max) - Math.max(p1.min, p2.min);
                if (o < overlap) {
                    overlap = o;
                    minimumNormal = axis;
                }
            }
        }

        for (Vector2 axis : axesB) {
            Projection p1 = project(a, axis);
            Projection p2 = project(b, axis);
            if (p1.max < p2.min || p2.max < p1.min) {
                return; // Separating axis found
            } else {
                double o = Math.min(p1.max, p2.max) - Math.max(p1.min, p2.min);
                if (o < overlap) {
                    overlap = o;
                    minimumNormal = axis;
                }
            }
        }

        if (minimumNormal == null) {
            return;
        }

        Vector2 centerV = Vector2Utils.subtract(b.position, a.position);
        if (Vector2Utils.dotProduct(centerV, minimumNormal) < 0) {
            minimumNormal = Vector2Utils.multiply(minimumNormal, -1);
        }

        // A simple way to find a collision point. This is not perfect but works for basic cases.
        Vector2 collisionPoint = findCollisionPoint(a, b);

        resolveCollision(a, b, Vector2Utils.normalize(minimumNormal), overlap, collisionPoint);
    }

    /**
     * A simple method to find a collision point between two polygons.
     * This can be improved for more accuracy.
     * @param a The first polygon.
     * @param b The second polygon.
     * @return The collision point.
     */
    private static Vector2 findCollisionPoint(PolygonBody a, PolygonBody b) {
        Vector2 ca = a.position;
        Vector2 cb = b.position;
        return new Vector2((ca.x + cb.x) / 2, (ca.y + cb.y) / 2);
    }


    /**
     * Checks for and resolves a collision between a circle and a polygon body using the Separating Axis Theorem (SAT).
     *
     * @param a The circle body.
     * @param b The polygon body.
     */
    public static void checkResolve(CircleBody a, PolygonBody b) {
        Vector2[] axes = b.getAxes();
        Vector2 minimumNormal = null;
        double overlap = Double.MAX_VALUE;

        for (Vector2 axis : axes) {
            Projection p1 = project(b, axis);
            double[] p2 = projectCircleOntoNormal(a, axis);
            double minA = p2[0], maxA = p2[1];

            if (p1.max < minA || maxA < p1.min) {
                return; // Separating axis found
            } else {
                double o = Math.min(p1.max, maxA) - Math.max(p1.min, minA);
                if (o < overlap) {
                    overlap = o;
                    minimumNormal = axis;
                }
            }
        }

        Vector2 closestVertex = findClosestVertex(a.position, b);
        Vector2 axisToClosest = Vector2Utils.normalize(Vector2Utils.subtract(closestVertex, a.position));
        Projection p1 = project(b, axisToClosest);
        double[] p2 = projectCircleOntoNormal(a, axisToClosest);
        double minA = p2[0], maxA = p2[1];

        if (p1.max < minA || maxA < p1.min) {
            return; // Separating axis found
        } else {
            double o = Math.min(p1.max, maxA) - Math.max(p1.min, minA);
            if (o < overlap) {
                overlap = o;
                minimumNormal = axisToClosest;
            }
        }


        if (minimumNormal == null) {
            return;
        }

        Vector2 centerV = Vector2Utils.subtract(b.position, a.position);
        if (Vector2Utils.dotProduct(centerV, minimumNormal) < 0) {
            minimumNormal = Vector2Utils.multiply(minimumNormal, -1);
        }

        Vector2 collisionPoint = Vector2Utils.add(a.position, Vector2Utils.multiply(Vector2Utils.normalize(minimumNormal), a.radius));
        resolveCollision(a, b, Vector2Utils.normalize(minimumNormal), overlap, collisionPoint);
    }

    private static Vector2 findClosestVertex(Vector2 center, PolygonBody polygon) {
        Vector2 closest = null;
        double minDistanceSq = Double.MAX_VALUE;
        for (Vector2 vertex : polygon.vertices) {
            Vector2 worldVertex = Vector2Utils.add(vertex, polygon.position);
            double distSq = Vector2Utils.distance(center, worldVertex);
            if (distSq < minDistanceSq) {
                minDistanceSq = distSq;
                closest = worldVertex;
            }
        }
        return closest;
    }

    private static double[] projectCircleOntoNormal(CircleBody a, Vector2 normal) {
        Vector2 radiusV = Vector2Utils.multiply(Vector2Utils.normalize(normal), a.radius);
        Vector2 l = Vector2Utils.subtract(a.position, radiusV), r = Vector2Utils.add(a.position, radiusV);
        return new double[]{Vector2Utils.dotProduct(l, normal), Vector2Utils.dotProduct(r, normal)};
    }
}
