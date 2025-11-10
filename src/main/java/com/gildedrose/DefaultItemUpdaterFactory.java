package com.gildedrose;

import com.gildedrose.Updater.*;

public class DefaultItemUpdaterFactory implements IUpdateFactory {
    @Override
    public IUpdater getUpdater(Item item) {
        if (item.name.contains("Sulfuras")) return new SulfurasUpdater();
        if (item.name.contains("Aged Brie")) return new AgedBrieUpdater();
        if (item.name.contains("Backstage passes")) return new BackStagePassUpdater();
        if (item.name.contains("Conjured")) return new ConjuredItemUpdater();

        return new DefaultItemUpdater();
    }
}
