package org.example.wudu.wdCookingPot.Function;

import org.bukkit.inventory.Inventory;

/**
 * 这是一个函数式接口，用于初始化物品栏内容
 * 函数式接口是指只有一个抽象方法的接口，可以用作lambda表达式的类型
 */
@FunctionalInterface  // 表示这是一个函数式接口，只能有一个抽象方法
public interface InventoryContentInit {

    /**
     * 初始化物品栏内容的方法
     * @param inventory 要初始化的物品栏对象
     */
    void initInventory(Inventory inventory);  // 抽象方法，用于定义物品栏初始化的逻辑
}
