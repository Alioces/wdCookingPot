package org.example.wudu.wdCookingPot.event;

import org.apache.commons.lang3.builder.HashCodeExclude;
import org.bukkit.entity.HumanEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

public class CookingPotListener implements Listener {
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

        // 获取烹饪锅中的四个格子中的物品
        ItemStack item1 = inv.getItem(0);
        ItemStack item2 = inv.getItem(1);
        ItemStack item3 = inv.getItem(2);
        ItemStack item4 = inv.getItem(3);

        // 判断是否所有格子都已放入食材
        if (item1 == null || item2 == null || item3 == null || item4 == null) {
            player.sendMessage("请将食材放入所有烹饪锅的格子！");
            return;
        }


    }
}
