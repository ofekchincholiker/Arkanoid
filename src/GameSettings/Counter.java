package GameSettings;

/**
 * The Counter class represents a simple counter that can be incremented, decremented,
 * and queried for its current value.
 */
public class Counter {
    private int c;

    /**
     * Increases the current count by a specified number.
     *
     * @param number the number to increase the count by.
     */
    public void increase(int number) {
        this.c += number;
    }

    /**
     * Decreases the current count by a specified number.
     *
     * @param number the number to decrease the count by.
     */
    public void decrease(int number) {
        this.c -= number;
    }

    /**
     * Returns the current count.
     *
     * @return the current count.
     */
    public int getValue() {
        return this.c;
    }
}
