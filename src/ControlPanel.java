import javax.swing.*;
import java.awt.*;

/**
 * A panel with controls for the physics simulation.
 */
public class ControlPanel extends JPanel {

    private final PhysicsLoop physicsLoop;
    private final FrameCanvas frameCanvas;

    /**
     * Creates a new ControlPanel.
     *
     * @param physicsLoop The physics loop to control.
     * @param frameCanvas The canvas to add objects to.
     */
    public ControlPanel(PhysicsLoop physicsLoop, FrameCanvas frameCanvas) {
        this.physicsLoop = physicsLoop;
        this.frameCanvas = frameCanvas;

        setLayout(new FlowLayout());

        JButton pauseButton = new JButton("Pause");
        pauseButton.addActionListener(e -> physicsLoop.togglePause());
        add(pauseButton);

        JButton addCircleButton = new JButton("Add Circle");
        addCircleButton.addActionListener(e -> frameCanvas.addRandomCircle());
        add(addCircleButton);

        JButton addRectangleButton = new JButton("Add Rectangle");
        addRectangleButton.addActionListener(e -> frameCanvas.addRandomRectangle());
        add(addRectangleButton);

        JButton addTriangleButton = new JButton("Add Triangle");
        addTriangleButton.addActionListener(e -> frameCanvas.addRandomTriangle());
        add(addTriangleButton);

        add(new JLabel("Gravity:"));
        JSlider gravitySlider = new JSlider(0, 100, (int) (9.81 * 5));
        gravitySlider.addChangeListener(e -> {
            JSlider source = (JSlider) e.getSource();
            PhysicsEngine.setGravity(source.getValue() / 5.0);
        });
        add(gravitySlider);

        add(new JLabel("Restitution:"));
        JSlider restitutionSlider = new JSlider(0, 100, 80);
        restitutionSlider.addChangeListener(e -> {
            JSlider source = (JSlider) e.getSource();
            frameCanvas.setRestitution(source.getValue() / 100.0);
        });
        add(restitutionSlider);
    }
}
