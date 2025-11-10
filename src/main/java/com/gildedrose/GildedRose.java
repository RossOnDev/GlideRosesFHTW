package com.gildedrose;

import com.gildedrose.Updater.IUpdater;

class GildedRose {
    Item[] items;
    private final IUpdateFactory updateFactory = new DefaultItemUpdaterFactory();

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {
        for (Item item : items) {
            IUpdater updater = updateFactory.getUpdater(item);
            updater.update(item);
        }
    }
}
