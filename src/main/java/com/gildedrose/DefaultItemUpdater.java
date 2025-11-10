package com.gildedrose;

public class DefaultItemUpdater extends AbstractItemUpdater {
    public void update(Item item) {
        if (item.quality > 0) {
            decreaseQuality(item, 1);
        }

        decrementSellIn(item);

        if (item.sellIn < 0 && item.quality > 0) {
            decreaseQuality(item, 1);
        }
    }
}
