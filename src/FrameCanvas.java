import objects.*;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

/**
 * The canvas where the physics simulation is drawn.
 */
public class FrameCanvas extends JPanel {
    List<RigidBody> objects;
    Dimension screenSize;

    /**
     * Creates a new FrameCanvas.
     *
     * @param dimension The dimensions of the canvas.
     */
    public FrameCanvas(Dimension dimension) {
        setBackground(Color.BLACK);
        setForeground(Color.WHITE);
        setSize(dimension);
        setFocusable(true);
    }

    /**
     * Adds a new random triangle to the simulation.
     */
    public void addRandomTriangle() {
        Vector2 position = new Vector2(15 + Math.random() * (screenSize.width - 30), 15 + Math.random() * (screenSize.height - 55));
        Vector2 v1 = new Vector2(-15 + Math.random() * 30, -15 + Math.random() * 30);
        Vector2 v2 = new Vector2(-15 + Math.random() * 30, -15 + Math.random() * 30);
        Vector2 v3 = new Vector2(-15 + Math.random() * 30, -15 + Math.random() * 30);
        objects.add(new TriangleBody(1000f, position, new Vector2(0, 0), v1, v2, v3, false));
    }

    /**
     * Paints the objects on the canvas.
     *
     * @param g The graphics context.
     */
    public void paint(Graphics g) {
        super.paint(g);
        g.setColor(Color.WHITE);
        if (objects != null) {
            for (RigidBody obj : objects) {
                obj.draw(g);
            }
        }
    }

    /**
     * @return The list of rigid bodies in the simulation.
     */
    public List<RigidBody> getObjects() {
        return objects;
    }

    /**
     * Adds a new random circle to the simulation.
     */
    public void addRandomCircle() {
        Vector2 position = new Vector2(15 + Math.random() * (screenSize.width - 30), 15 + Math.random() * (screenSize.height - 55));
        double radius = 15f + Math.random() * 15f;
        objects.add(new CircleBody(1000f, position, new Vector2(0, 0), radius, false));
    }

    /**
     * Adds a new random rectangle to the simulation.
     */
    public void addRandomRectangle() {
        Vector2 position = new Vector2(15 + Math.random() * (screenSize.width - 30), 15 + Math.random() * (screenSize.height - 55));
        double width = 30f + Math.random() * 30f;
        double height = 30f + Math.random() * 30f;
        objects.add(new RectangleBody(1000f, position, new Vector2(0, 0), width, height, false));
    }

    /**
     * Sets the restitution for all objects.
     *
     * @param restitution The new restitution value.
     */
    public void setRestitution(double restitution) {
        for (RigidBody obj : objects) {
            obj.restitution = restitution;
        }
    }

    /**
     * Sets the size of the screen and initializes the objects in the simulation.
     *
     * @param screenSize The size of the screen.
     */
    public void setScreenSize(Dimension screenSize) {
        this.screenSize = screenSize;
        setSize(screenSize);
        objects = new ArrayList<>();
        Vector2 position;
        double radius, mass;

        for (int i = 0; i < 10; i++) {
            position = new Vector2(15 + Math.random() * (PhysicsEngine.WINDOW_DIMENSION.width - 30), 15 + Math.random() * ((PhysicsEngine.WINDOW_DIMENSION.height - 55)));
            radius = 15f + Math.random() * 15f;
            mass = 500f + Math.random() * 70000f;

            if (i % 2 == 0) {
                objects.add(new RectangleBody(1000f, position, new Vector2(0, 0), radius * 2, radius * 2, false));
            } else
                objects.add(new CircleBody(1000f, position, new Vector2(0, 0), radius, false));
        }

        double w = screenSize.width, h = screenSize.height;
        objects.add(new RectangleBody(1000f, new Vector2(-5, h / 2f), new Vector2(0, 0), 50, h, true));
        objects.add(new RectangleBody(1000f, new Vector2(w + 5, h / 2f), new Vector2(0, 0), 50, h, true));
        objects.add(new RectangleBody(1000f, new Vector2(w / 2f, h), new Vector2(0, 0), w - 50, 50, true));
        objects.add(new RectangleBody(1000f, new Vector2(w / 2f, 0), new Vecto...
[truncated due to length]
