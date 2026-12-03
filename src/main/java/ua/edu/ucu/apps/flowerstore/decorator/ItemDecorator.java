package ua.edu.ucu.apps.flowerstore.decorator;

import ua.edu.ucu.apps.flowerstore.store.Item;

/**
 * Base decorator: keeps the wrapped item and forwards to it. Concrete decorators call super and
 * add only what they bring (their own price and description).
 */
public abstract class ItemDecorator implements Item {
    protected final Item item;

    protected ItemDecorator(Item item) {
        if (item == null) {
            throw new IllegalArgumentException("item must not be null");
        }
        this.item = item;
    }

    @Override
    public double getPrice() {
        return item.getPrice();
    }

    @Override
    public String getDescription() {
        return item.getDescription();
    }
}
