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
import org.example.wudu.wdCookingPot.item.food.FoodItem;
import org.example.wudu.wdCookingPot.item.food.FoodManager;
import org.jetbrains.annotations.Nullable;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/**
 * 烹饪锅事件监听器类，用于处理玩家与烹饪锅相关的交互事件
 */
public class CookingPotListener implements Listener {

    private final CookingPotManager cookingPotManager; // 烹饪锅管理器，用于管理烹饪锅相关功能

    private final FoodManager foodManager;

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

        ItemStack clickedItem = event.getCurrentItem();

        // 检查点击的是否是按钮
        if (clickedItem == null || !isButton(clickedItem)) {
            return;
        }
        // 取消事件，防止物品被移动
        event.setCancelled(true);

        // 获取烹饪锅中的物品
        List<ItemStack> itemStacks = Arrays.asList(inv.getStorageContents()).stream()
                .filter(Objects::nonNull)
                .toList();

        // 获得烹饪锅中的真正的食物
        List<FoodItem> foodItems = itemStacks.stream()
                .filter(itemStack -> getFoodItemId(itemStack) != null)
                .map(itemStack -> foodManager.getFoodMap().get(getFoodItemId(itemStack)))
                .toList();
        plugin.getLogger().info(foodItems.toString());

//        // 获得在同等配方中优先级最高且第一个的配方,有可能没有
//        RecipeExamine<Recipe> recipeExamine = (RecipeExamine<Recipe>) cookingPotManager.getRecipes().stream()
//                .filter(r -> ((RecipeExamine<Recipe>)r).isMadeRecipe(foodItems))
//                .findFirst()
//                .orElse(null);
//
//        if (recipeExamine == null){
//            player.sendMessage("无法制作任何食物");
//            return;
//        }
//        plugin.getLogger().info(recipeExamine.toString());
    }

    private boolean isButton(ItemStack clickedItem) {
        return clickedItem.getItemMeta().getDisplayName().equals("煮饭！") && getFoodItemId(clickedItem) == null;
    }

    @Nullable
    private Integer getFoodItemId(ItemStack itemStack) {
        PersistentDataContainer pdc = itemStack.getItemMeta().getPersistentDataContainer();
        if (pdc.get(cookingPotManager.getNamespacedKeyMap().get("FoodItem"), PersistentDataType.STRING) == null){
            return null;
        }
        return pdc.get(cookingPotManager.getNamespacedKeyMap().get("FoodItemId"), PersistentDataType.INTEGER);
    }
}
