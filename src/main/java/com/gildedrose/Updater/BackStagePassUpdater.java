package com.gildedrose.Updater;

import com.gildedrose.Item;

public class BackStagePassUpdater extends AbstractItemUpdater {
    @Override
    public void update(Item item) {
        if (item.sellIn == 0) {
            decreaseQuality(item, item.quality);
        } else if (item.sellIn <= 5) {
            increaseQuality(item, 3);
        } else if (item.sellIn <= 10) {
            increaseQuality(item, 2);
        }
    }
}
