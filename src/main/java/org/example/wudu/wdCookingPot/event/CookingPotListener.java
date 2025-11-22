package org.example.wudu.wdCookingPot.event;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.java.JavaPlugin;
import org.example.wudu.wdCookingPot.CookingPotManager;
import org.example.wudu.wdCookingPot.item.FoodItem;
import org.jetbrains.annotations.Nullable;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class CookingPotListener implements Listener {

    private final CookingPotManager cookingPotManager;

    private final JavaPlugin plugin;

    public CookingPotListener(CookingPotManager cookingPotManager) {
        this.cookingPotManager = cookingPotManager;
        this.plugin = cookingPotManager.getPlugin();
    }

    @EventHandler
    public void onPlayerCooking(InventoryClickEvent event){
        if (!(event.getWhoClicked() instanceof Player)) {
            return; // 只处理玩家的点击
        }

        Player player = (Player) event.getWhoClicked();
        Inventory inv = event.getInventory();

        // 获取InventoryView并检查当前打开的界面标题是否为“烹饪锅”
        String title = event.getView().getTitle();
        if (!"烹饪锅".equals(title)) {
            return; // 如果不是烹饪锅界面，忽略
        }

        // 获取烹饪锅中的物品
        List<ItemStack> itemStacks = List.of(inv.getStorageContents());
        List<FoodItem> foodItems = itemStacks.stream()
                .filter(itemStack -> getFoodItemId(itemStack) != null)
                .map(itemStack -> cookingPotManager.getFoodMap().get(getFoodItemId(itemStack)))
                .toList();


    }

    @Nullable
    private Integer getFoodItemId(ItemStack itemStack) {
        PersistentDataContainer pdc = itemStack.getItemMeta().getPersistentDataContainer();
        return pdc.get(cookingPotManager.getNamespacedKeyMap().get("FoodItem_Id"), PersistentDataType.INTEGER);
    }
}
