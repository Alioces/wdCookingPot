package org.example.wudu.wdCookingPot.Function;

import org.bukkit.inventory.Inventory;

@FunctionalInterface
public interface InventoryContentInit {
    public void initInventory(Inventory inventory);
}
