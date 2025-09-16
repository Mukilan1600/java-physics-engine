import java.awt.event.KeyEvent;
import objects.RigidBody;
import objects.Vector2;

import java.awt.event.*;
import java.util.List;

/**
 * Handles user input for the physics simulation.
 */
public class InputHandler implements KeyListener, MouseListener, MouseMotionListener {

    private final boolean[] keysPressed = new boolean[4];
    private Vector2 mousePosition = new Vector2(0, 0);
    private boolean mousePressed = false;

    /**
     * @return The array of keys currently being pressed.
     */
    public boolean[] getKeysPressed() {
        return keysPressed;
    }

    public Vector2 getMousePosition() {
        return mousePosition;
    }

    public boolean isMousePressed() {
        return mousePressed;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            keysPressed[0] = true;
        }
        if (e.getKeyCode() == KeyEvent.VK_UP) {
            keysPressed[1] = true;
        }
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            keysPressed[2] = true;
        }
        if (e.getKeyCode() == KeyEvent.VK_DOWN) {
            keysPressed[3] = true;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            keysPressed[0] = false;
        }
        if (e.getKeyCode() == KeyEvent.VK_UP) {
            keysPressed[1] = false;
        }
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            keysPressed[2] = false;
        }
        if (e.getKeyCode() == KeyEvent.VK_DOWN) {
            keysPressed[3] = false;
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void mouseClicked(MouseEvent e) {
    }

    @Override
    public void mousePressed(MouseEvent e) {
        mousePressed = true;
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        mousePressed = false;
    }

    @Override
    public void mouseEntered(MouseEvent e) {
    }

    @Override
    public void mouseExited(MouseEvent e) {
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        mousePosition = new Vector2(e.getX(), e.getY());
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        mousePosition = new Vector2(e.getX(), e.getY());
    }
}
