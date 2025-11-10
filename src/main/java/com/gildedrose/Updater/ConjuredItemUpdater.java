package com.gildedrose.Updater;

import com.gildedrose.Item;

public class ConjuredItemUpdater extends AbstractItemUpdater {
    @Override
    public void update(Item item) {
        if (item.quality == 1) {
            decreaseQuality(item, 1);
        }
        else if (item.quality > 0) {
            decreaseQuality(item, 2);
        }

        decrementSellIn(item);

        if (item.sellIn < 0 && item.quality > 0) {
            decreaseQuality(item, 2);
        }
    }
}
