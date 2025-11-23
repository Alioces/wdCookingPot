package org.example.wudu.wdCookingPot.Function;

import org.bukkit.inventory.meta.ItemMeta;

@FunctionalInterface
public interface ItemMetaInit {
    ItemMeta setItemMeta(ItemMeta meta);
}
