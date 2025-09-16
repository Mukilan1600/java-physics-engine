package objects;

import java.awt.*;

/**
 * An interface for objects that can be drawn on the screen.
 */
public interface GraphicObject {
    /**
     * Draws the object on the screen.
     *
     * @param g The graphics context.
     */
    void draw(Graphics g);
}
