import javax.swing.*;
import java.awt.*;

/**
 * The main window of the application.
 */
public class GUIFrame extends JFrame {

    /**
     * Creates a new GUIFrame.
     *
     * @param canvas       The canvas to display the simulation on.
     * @param dimension    The dimensions of the window.
     * @param inputHandler The input handler for the application.
     * @param physicsLoop  The physics loop for the application.
     */
    public GUIFrame(FrameCanvas canvas, Dimension dimension, InputHandler inputHandler, PhysicsLoop physicsLoop) {
        canvas.addKeyListener(inputHandler);
        canvas.addMouseListener(inputHandler);
        canvas.addMouseMotionListener(inputHandler);

        setLayout(new BorderLayout());
        add(canvas, BorderLayout.CENTER);
        add(new ControlPanel(physicsLoop, canvas), BorderLayout.SOUTH);

        setSize(dimension);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);

        Dimension contentSize = getContentPane().getSize();
        canvas.setScreenSize(contentSize);
    }
}
