package org.example.wudu.wdCookingPot.item.food;

import net.kyori.adventure.text.Component;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;
import org.example.wudu.wdCookingPot.CookingPotManager;

import java.util.Arrays;

/**
 * 食物物品工厂类，用于创建和配置食物物品
 */
public class FoodItemFactory {

    /**
     * 烹饪锅管理器，用于管理插件相关的功能
     */
    public static CookingPotManager manager;
    /**
     * 创建食物物品的方法
     * @param foodItem 食物物品对象，包含食物的各种属性
     * @return 返回配置好的物品堆栈
     */
    public static ItemStack createFoodItem(FoodItem foodItem){
        // 记录创建食物物品的日志
        manager.getPlugin().getLogger().info(foodItem.getName() + ":" + foodItem.getMaterial());
        // 创建基于食物材料类型的新物品堆栈
        ItemStack customItem = new ItemStack(foodItem.getMaterial());
        // 获取物品的元数据
        ItemMeta meta = customItem.getItemMeta();

        // 设置物品的自定义名称
        meta.customName(Component.newline().content(foodItem.getName()));
        // 设置物品的描述信息（Lore），包含各种营养指数
        meta.lore(
                Arrays.asList(
                        Component.newline().content("§7蔬菜指数："+ foodItem.vegetableLevel),
                        Component.newline().content("§7肉类指数："+ foodItem.meatLevel),
                        Component.newline().content("§7蛋类指数："+ foodItem.eggLevel),
                        Component.newline().content("§7怪物指数："+ foodItem.monsterLevel),
                        Component.newline().content("§7饱餐指数："+ foodItem.saturation),
                        Component.newline().content("§7解渴指数："+ foodItem.thirst),
                        Component.newline().content("§7治愈指数："+ foodItem.heal)
                )
        );

        // 获取持久化数据容器，用于存储自定义数据
        PersistentDataContainer pdc = meta.getPersistentDataContainer();
        // 存储食物名称到持久化数据容器
        pdc.set(manager.getNamespacedKeyMap().get("FoodItem"), PersistentDataType.STRING, foodItem.getName());
        // 存储食物ID到持久化数据容器
        pdc.set(manager.getNamespacedKeyMap().get("FoodItemId"),PersistentDataType.INTEGER, foodItem.getId());

        // 设置修改后的元数据到物品堆栈
        customItem.setItemMeta(meta);

        // 返回配置完成的物品堆栈
        return customItem;
    }
}
