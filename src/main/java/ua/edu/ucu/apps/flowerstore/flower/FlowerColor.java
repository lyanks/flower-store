package ua.edu.ucu.apps.flowerstore.flower;

/**
 * Flower colours. Each colour keeps its hex code and {@link #toString()} returns it.
 *
 * <p>An enum is better than a {@code String} field with a setter: the compiler allows only these
 * values, while a {@code setColor(String)} would let through typos ("rde"), {@code null}, empty
 * strings and anything that is not a colour at all.
 */
public enum FlowerColor {
    RED("#FF0000"),
    BLUE("#0000FF"),
    WHITE("#FFFFFF"),
    YELLOW("#FFFF00");

    private final String hex;

    FlowerColor(String hex) {
        this.hex = hex;
    }

    @Override
    public String toString() {
        return hex;
    }
}
