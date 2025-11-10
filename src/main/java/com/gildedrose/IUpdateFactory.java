package com.gildedrose;

import com.gildedrose.Updater.IUpdater;

public interface IUpdateFactory {
    IUpdater getUpdater(Item Item);
}
