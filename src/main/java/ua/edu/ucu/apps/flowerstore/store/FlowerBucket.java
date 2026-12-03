package ua.edu.ucu.apps.flowerstore.store;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * A bucket of packs. getPrice() asks each pack for its price ({@code pack.getPrice()}) and does not
 * reach through the pack to the flower ({@code pack.getFlower().getPrice() * pack.getQuantity()}):
 * that is the Law of Demeter. The bucket only talks to its direct friend, the pack, and if the
 * way a pack is priced changes, the bucket does not.
 */
public class FlowerBucket implements Item {
    private final List<FlowerPack> packs = new ArrayList<>();

    public void add(FlowerPack pack) {
        if (pack == null) {
            throw new IllegalArgumentException("pack must not be null");
        }
        packs.add(pack);
    }

    public List<FlowerPack> getPacks() {
        return Collections.unmodifiableList(packs);
    }

    @Override
    public double getPrice() {
        double total = 0;
        for (FlowerPack pack : packs) {
            total += pack.getPrice();
        }
        return total;
    }

    @Override
    public String getDescription() {
        return "Flower bucket";
    }
}
