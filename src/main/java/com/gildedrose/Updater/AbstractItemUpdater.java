package com.gildedrose.Updater;

import com.gildedrose.Item;

public abstract class AbstractItemUpdater implements IUpdater {
    protected void increaseQuality(Item item, int amount) {
        item.quality = Math.min(50, item.quality + amount);
    }

    protected void decreaseQuality(Item item, int amount) {
        item.quality = Math.max(0, item.quality - amount);
    }

    protected void decrementSellIn(Item item) {
        if (item.sellIn > 0) {
            item.sellIn = item.sellIn - 1;
        }
    }
}
