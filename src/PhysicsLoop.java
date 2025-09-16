import objects.RigidBody;
import objects.Vector2;
import objects.Vector2Utils;

import java.util.List;

/**
 * The main loop for the physics simulation.
 */
public class PhysicsLoop implements Runnable {

    private final FrameCanvas canvas;
    private final List<RigidBody> objects;
    private final InputHandler inputHandler;
    private boolean running = true;
    private boolean paused = false;
    private RigidBody selectedBody = null;
    private Vector2 lastMousePosition = null;

    /**
     * Creates a new PhysicsLoop.
     *
     * @param canvas       The canvas to update.
     * @param inputHandler The input handler for the application.
     */
    public PhysicsLoop(FrameCanvas canvas, InputHandler inputHandler) {
        this.canvas = canvas;
        this.objects = canvas.getObjects();
        this.inputHandler = inputHandler;
    }

    /**
     * Stops the physics loop.
     */
    public void stop() {
        running = false;
    }

    /**
     * Toggles the paused state of the simulation.
     */
    public void togglePause() {
        paused = !paused;
    }

    /**
     * The main run method for the physics loop.
     */
    @Override
    public void run() {
        long lastTime = System.nanoTime();
        double amountOfTicks = 60.0;
        double ns = 1000000000 / amountOfTicks;
        double delta = 0;
        long timer = System.currentTimeMillis();
        int frames = 0;

        while (running) {
            long now = System.nanoTime();
            delta += (now - lastTime) / ns;
            lastTime = now;

            if (!paused) {
                while (delta >= 1) {
                    update(1.0 / amountOfTicks);
                    delta--;
                }
            }

            canvas.repaint();
            frames++;

            if (System.currentTimeMillis() - timer > 1000) {
                timer += 1000;
                System.out.println("FPS: " + frames);
                frames = 0;
            }
        }
    }

    /**
     * Updates the physics simulation.
     *
     * @param deltaTime The time since the last update.
     */
    private void update(double deltaTime) {
        handleMouseInput();

        for (int i = 0; i < objects.size(); i++) {
            RigidBody obj1 = objects.get(i);
            if (obj1 != selectedBody) {
                obj1.move(deltaTime, PhysicsEngine.g);
            }

            for (int j = i + 1; j < objects.size(); j++) {
                RigidBody obj2 = objects.get(j);
                obj1.checkAndResolveCollision(obj2, null); // Passing null for Graphics for now
            }
        }

        // Handle keyboard input for the first object
        Vector2 translation = Vector2.VECTOR2_ZERO();
        boolean[] keysPressed = inputHandler.getKeysPressed();

        if (keysPressed[0])
            translation.x += 1f;
        if (keysPressed[1])
            translation.y -= 1f;
        if (keysPressed[2])
            translation.x -= 1f;
        if (keysPressed[3])
            translation.y += 1f;

        if (translation.x != 0 || translation.y != 0) {
            objects.get(0).accelerate(Vector2Utils.multiply(Vector2Utils.normalize(translation), 15f * PhysicsEngine.METRIC_SCALE_FACTOR * deltaTime));
        }
    }

    private void handleMouseInput() {
        if (inputHandler.isMousePressed()) {
            if (selectedBody == null) {
                for (RigidBody body : objects) {
                    if (body.contains(inputHandler.getMousePosition())) {
                        selectedBody = body;
                        break;
                    }
                }
            }
        } else {
            if (selectedBody != null) {
                if (lastMousePosition != null) {
                    Vector2 velocity = Vector2Utils.subtract(inputHandler.getMousePosition(), lastMousePosition);
                    selectedBody.accelerate(Vector2Utils.multiply(velocity, 0.1)); // Adjust multiplier for desired "throw" effect
                }
                selectedBody = null;
            }
        }

        if (selectedBody != null) {
            selectedBody.moveTo(inputHandler.getMousePosition());
            selectedBody.velocity = Vector2.VECTOR2_ZERO; // Stop movement while dragging
            selectedBody.angularVelocity = 0;
        }

        lastMousePosition = inputHandler.getMousePosition();
    }
}
