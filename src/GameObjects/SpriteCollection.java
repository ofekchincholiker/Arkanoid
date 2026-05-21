package GameObjects;

import biuoop.DrawSurface;
import java.util.ArrayList;
import java.util.List;

/**
 * This class holds a collection of Sprite objects and provides methods to manage and interact with them.
 */
public class SpriteCollection {
    private final List<Sprite> sprites;

    /**
     * Constructs a new SpriteCollection object.
     */
    public SpriteCollection() {
        this.sprites = new ArrayList<>();
    }

    /**
     * Adds a sprite to the collection.
     *
     * @param s the sprite to add.
     */
    public void addSprite(Sprite s) {
        this.sprites.add(s);
    }

    /**
     * Notifies all sprites that time has passed by calling their timePassed() method.
     */
    public void notifyAllTimePassed() {
        List<Sprite> spritesCopy = new ArrayList<>(sprites);
        for (Sprite sprite : spritesCopy) {
            sprite.timePassed();
        }
    }

    /**
     * Draws all sprites on the given DrawSurface by calling their drawOn(d) method.
     *
     * @param d the DrawSurface on which to draw the sprites.
     */
    public void drawAllOn(DrawSurface d) {
        for (Sprite sprite : this.sprites) {
            sprite.drawOn(d);
        }
    }

    /**
     * Removes a sprite from the collection.
     *
     * @param s the sprite to remove.
     */
    public void removeSprite(Sprite s) {
        sprites.remove(s);
    }
}
