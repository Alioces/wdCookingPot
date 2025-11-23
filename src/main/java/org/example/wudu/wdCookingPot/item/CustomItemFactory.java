package org.example.wudu.wdCookingPot.item;

import net.kyori.adventure.text.Component;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;
import org.example.wudu.wdCookingPot.CookingPotManager;
import org.example.wudu.wdCookingPot.Function.ItemMetaInit;
import org.example.wudu.wdCookingPot.item.food.FoodItem;

import java.util.Arrays;

public class CustomItemFactory {
    /**
     * 烹饪锅管理器，用于管理插件相关的功能
     */
    public static CookingPotManager manager;
    /**
     * 创建食物物品的方法
     * @param item 食物物品对象，包含食物的各种属性
     * @return 返回配置好的物品堆栈
     */
    public static ItemStack createFoodItem(CustomItem item, ItemMetaInit metaInit){
        // 记录创建食物物品的日志
        manager.getPlugin().getLogger().info(item.getName() + ":" + item.getMaterial());
        // 创建基于食物材料类型的新物品堆栈
        ItemStack customItem = new ItemStack(item.getMaterial());

        // 设置修改后的元数据到物品堆栈
        customItem.setItemMeta(metaInit.setItemMeta(customItem.getItemMeta()));

        // 返回配置完成的物品堆栈
        return customItem;
    }
}
