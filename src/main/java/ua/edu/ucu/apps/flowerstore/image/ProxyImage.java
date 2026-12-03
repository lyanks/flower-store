package ua.edu.ucu.apps.flowerstore.image;

import java.nio.file.Path;

/**
 * A virtual proxy for RealImage: the real image is loaded on the first display, and only once.
 * Creating the proxy costs nothing.
 */
public class ProxyImage implements MyImage {
    private final Path path;
    private RealImage realImage;

    public ProxyImage(Path path) {
        if (path == null) {
            throw new IllegalArgumentException("path must not be null");
        }
        this.path = path;
    }

    @Override
    public synchronized String display() {
        if (realImage == null) {
            realImage = new RealImage(path);
        }
        return realImage.display();
    }
}
