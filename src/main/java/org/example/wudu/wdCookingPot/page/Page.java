package org.example.wudu.wdCookingPot.page;

import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.example.wudu.wdCookingPot.Function.InventoryContentInit;

public class Page {
    public static void openCookingPotGUI(Player player, Inventory gui, InventoryContentInit content) {
        // 这里可以添加GUI的具体内容和功能逻辑
        // 例如添加材料槽、结果槽、燃料槽等
        content.initInventory(gui);

        player.openInventory(gui); // 打开界面
    }
}
