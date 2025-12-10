package org.example.wudu.wdCookingPot.event;

import lombok.Data;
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
import org.example.wudu.wdCookingPot.Function.FoodItemTreatment;
import org.example.wudu.wdCookingPot.item.food.FoodItem;
import org.example.wudu.wdCookingPot.item.food.FoodItemFactory;
import org.example.wudu.wdCookingPot.item.food.FoodManager;
import org.example.wudu.wdCookingPot.item.recipe.Recipe;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * 烹饪锅事件监听器类，用于处理玩家与烹饪锅相关的交互事件
 */
public class CookingPotListener implements Listener {
/**
 * 物品栏物品索引类，用于记录物品在物品栏中的位置和物品堆信息
 */
    @Data
    class InventoryItemIndex{
        private final int locationIndex; // 物品在物品栏中的位置索引

        private final ItemStack itemStack; // 物品堆对象，包含物品的数量和其他属性

    /**
     * 构造函数，初始化物品栏物品索引
     * @param locationIndex 物品在物品栏中的位置索引
     * @param itemStack 物品堆对象
     */
        InventoryItemIndex(int locationIndex, ItemStack itemStack) {
            this.locationIndex = locationIndex;
            this.itemStack = itemStack;
        }
    }

/**
 * 烹饪锅管理器，用于管理烹饪锅相关功能
 */
    private final CookingPotManager cookingPotManager; // 烹饪锅管理器，用于管理烹饪锅相关功能

/**
 * 食物管理器，用于管理食物相关功能
 */
    private final FoodManager foodManager;

/**
 * Java插件实例，用于访问插件功能
 */
    private final JavaPlugin plugin; // Java插件实例，用于访问插件功能

    /**
     * 构造函数，初始化烹饪锅监听器
     * @param cookingPotManager 烹饪锅管理器实例
     */
    public CookingPotListener(CookingPotManager cookingPotManager) {
        this.cookingPotManager = cookingPotManager;
        this.plugin = cookingPotManager.getPlugin();
        this.foodManager = cookingPotManager.getFoodManager();
    }

    /**
     * 处理玩家点击物品栏的事件
     * @param event 物品栏点击事件
     */
    @EventHandler
    public void onPlayerCooking(InventoryClickEvent event){
        // 检查点击者是否为玩家，非玩家则直接返回
        if (!(event.getWhoClicked() instanceof Player)) {
            return; // 只处理玩家的点击
        }

        Player player = (Player) event.getWhoClicked(); // 获取点击的玩家对象
        Inventory inv = event.getInventory(); // 获取点击的物品栏

        // 获取InventoryView并检查当前打开的界面标题是否为“烹饪锅”
        String title = event.getView().getTitle();
        if (!"烹饪锅".equals(title)) {
            return; // 如果不是烹饪锅界面，忽略
        }

        // 获取被点击的物品堆栈对象
        // ItemStack 是 Minecraft/Bukkit API 中表示物品堆栈的类，包含了物品的数量、类型等信息
        // getCurrentItem() 方法返回玩家在交互界面中点击的物品槽位的物品堆栈
        ItemStack clickedItem = event.getCurrentItem();

        // 检查点击的是否是按钮
        if (clickedItem == null || !isButton(clickedItem)) {
            return;
        }

        // 取消事件，防止物品被移动
        event.setCancelled(true);

        // 获取烹饪锅中的物品
        AtomicInteger index = new AtomicInteger(0);
        List<InventoryItemIndex> itemStacks = Arrays.stream(inv.getStorageContents())
                .map(itemStack -> new InventoryItemIndex(index.getAndIncrement(),itemStack))
                .filter(inventoryItemIndex -> inventoryItemIndex.getItemStack() != null)
                .toList();

        // 获得烹饪锅中的真正的食物
        List<FoodItem> foodItems = itemStacks.stream()
                .map(InventoryItemIndex::getItemStack)
                .filter(itemStack -> getFoodItemId(itemStack) != null)
                .map(itemStack -> {
                    // 创建一个临时FoodItem对象，使用foodManager中的食物映射表获取对应的食物信息
                    // 参数itemStack用于获取食物ID
                    FoodItem temp = new FoodItem(foodManager.getFoodMap().get(getFoodItemId(itemStack)));
                    // 设置临时食物对象的数量，使用itemStack中的数量
                    temp.setQuantity(itemStack.getAmount());
                    // 返回设置好数量的临时食物对象
                    return temp;
                })
                .toList();

        // 获得在同等配方中优先级最高且第一个的配方,有可能没有
        Recipe recipe = cookingPotManager.getFoodManager().getRecipes().stream()
                .filter(r -> r.getFoodCondition().isMadeRecipe(foodItems))
                .findFirst()
                .orElse(null);

        // 遍历物品堆栈列表，将每个物品位置设置为null
        itemStacks.forEach(inventoryItemIndex -> inv.setItem(inventoryItemIndex.getLocationIndex(),null));
        // 检查配方是否为空
        if (recipe == null){
            // 如果配方为空，发送无法制作的消息
            player.sendMessage("无法制作任何食物");
            // 遍历食物列表，将所有食物给予玩家
            foodItems.forEach(foodItem -> player.give(FoodItemFactory.createFoodItemStack(foodItem)));
            return;  // 结束方法执行
        }

        // 如果配方不为空，发送成功制作的消息
        player.sendMessage("成功制作出美食！！");
        // 遍历食物列表，将每种食物的数量减1
        foodItems.forEach(f -> f.setQuantity(f.getQuantity() - 1));
        // 创建新的食物列表，包含原有食物和制作出的新食物
        List<FoodItem> reF = new ArrayList<>(foodItems);
        // 记录日志：缩减物品的情况
        plugin.getLogger().info("丢给玩家的物品-1："+ foodItems);
        reF.addAll(
                recipe.makeFood().stream()
                        .map(foodItem -> foodManager.getFoodMap().get(foodManager.getFoodNameToIdMap().get(foodItem.getName())))
                        .toList()
        );

        // 记录日志：输出给予玩家的物品列表
        plugin.getLogger().info("丢给玩家的物品："+ reF);
        // 记录日志：输出配方产物列表
        plugin.getLogger().info("配方的情况："+ recipe);

        // 使用Stream处理食物列表，过滤出数量大于0的食物，然后给予玩家
        reF.stream()
                .filter(foodItem -> foodItem.getQuantity() > 0)
                .forEach(foodItem -> player.give(FoodItemFactory.createFoodItemStack(foodItem)));
    }

/**
 * 检查点击的物品是否为特定的按钮
 * @param clickedItem 被点击的物品堆栈
 * @return 如果物品的显示名称为"煮饭！"且没有关联的食物ID，则返回true；否则返回false
 */
    private boolean isButton(ItemStack clickedItem) {
    // 检查物品的显示名称是否等于"煮饭！"，并且获取物品的食物ID是否为null
        return clickedItem.getItemMeta().getDisplayName().equals("煮饭！") && getFoodItemId(clickedItem) == null;
    }

/**
 * 从物品栈中获取食物项目的ID
 * @param itemStack 要检查的物品栈
 * @return 如果存在则返回食物项目的ID，否则返回null
 */
    @Nullable
    private Integer getFoodItemId(ItemStack itemStack) {
    // 获取物品的持久化数据容器
        PersistentDataContainer pdc = itemStack.getItemMeta().getPersistentDataContainer();
    // 检查是否存在"FoodItem"标记
        if (pdc.get(cookingPotManager.getNamespacedKeyMap().get("FoodItem"), PersistentDataType.STRING) == null){
        // 如果不存在，返回null
            return null;
        }
    // 如果存在标记，则返回对应的ID
        return pdc.get(cookingPotManager.getNamespacedKeyMap().get("FoodItemId"), PersistentDataType.INTEGER);
    }

    // 我好像一个傻逼
    private void returnItems(List<FoodItem> foodItem, FoodItemTreatment treatment){
        foodItem.forEach(treatment::treatment);
    }
}
