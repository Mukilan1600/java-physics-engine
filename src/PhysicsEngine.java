import objects.Vector2;
import java.awt.Dimension;

/**
 * The main class for the physics engine.
 */
public class PhysicsEngine {
    /**
     * The dimensions of the application window.
     */
    static final Dimension WINDOW_DIMENSION;

    /**
     * The gravity vector.
     */
    static Vector2 g;

    /**
     * A scaling factor to convert between pixels and meters.
     */
    static final float METRIC_SCALE_FACTOR = 15f;


    static {
        WINDOW_DIMENSION = new Dimension(1100, 600);
        g = new Vector2(0, 9.81f * METRIC_SCALE_FACTOR);
    }

    /**
     * Sets the gravity value.
     *
     * @param gravity The new gravity value.
     */
    public static void setGravity(double gravity) {
        g = new Vector2(0, gravity * METRIC_SCALE_FACTOR);
    }

    /**
     * The main entry point of the application.
     *
     * @param args Command line arguments (not used).
     */
    public static void main(String[] args) {
        FrameCanvas canvas = new FrameCanvas(WINDOW_DIMENSION);
        InputHandler inputHandler = new InputHandler();
        PhysicsLoop physicsLoop = new PhysicsLoop(canvas, inputHandler);
        new GUIFrame(canvas, WINDOW_DIMENSION, inputHandler, physicsLoop);
        new Thread(physicsLoop).start();
    }
}
