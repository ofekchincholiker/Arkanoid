package GameObjects;

/**
 * The HitNotifier interface represents an object that can notify listeners when hit events occur.
 */
public interface HitNotifier {

    /**
     * Adds a hit listener to the list of listeners.
     *
     * @param hl the hit listener to add.
     */
    void addHitListener(HitListener hl);

    /**
     * Removes a hit listener from the list of listeners.
     *
     * @param hl the hit listener to remove.
     */
    void removeHitListener(HitListener hl);
}
