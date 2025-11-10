package com.gildedrose;

public class DefaultItemUpdaterFactory implements IUpdateFactory {
    @Override
    public IUpdater getUpdater(Item item) {
        if (item.name.contains("Sulfuras, Hand of Ragnaros")) return new SulfurasUpdater();
        if (item.name.contains("Aged Brie")) return new AgedBrieUpdater();

        return new DefaultItemUpdater();
    }
}
