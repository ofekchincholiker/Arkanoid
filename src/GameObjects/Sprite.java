package GameObjects;
import biuoop.DrawSurface;

/**
 * The Sprite interface represents objects that can be drawn on the screen and that can be notified when time passes.
 */
public interface Sprite {
    /**
     * Draws the sprite on the given DrawSurface.
     *
     * @param d the DrawSurface on which to draw the sprite.
     */
    void drawOn(DrawSurface d);

    /**
     * Notifies the sprite that time has passed.
     */
    void timePassed();
}

