package org.example.wudu.wdCookingPot.page;

import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.example.wudu.wdCookingPot.Function.InventoryContentInit;

/**
 * Page类，用于管理游戏中的界面相关功能
 * 目前提供了打开烹饪锅GUI的方法
 */
public class Page {
    /**
     * 打开烹饪锅界面
     * @param player 打开界面的玩家对象
     * @param gui 要打开的界面库存对象
     * @param content 界面内容初始化对象，用于设置界面的具体内容和功能
     */
    public static void openCookingPotGUI(Player player, Inventory gui, InventoryContentInit content) {
        // 这里可以添加GUI的具体内容和功能逻辑
        // 例如添加材料槽、结果槽、燃料槽等
        content.initInventory(gui); // 初始化界面内容

        player.openInventory(gui); // 打开界面
    }
}
