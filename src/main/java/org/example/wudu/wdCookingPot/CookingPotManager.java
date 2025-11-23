package org.example.wudu.wdCookingPot;

import lombok.Getter;
import org.bukkit.NamespacedKey;
import org.bukkit.plugin.java.JavaPlugin;
import org.example.wudu.wdCookingPot.item.CustomItem;
import org.example.wudu.wdCookingPot.item.food.FoodItem;
import org.example.wudu.wdCookingPot.item.recipe.Recipe;
import org.example.wudu.wdCookingPot.utils.PluginConfigLoader;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * 烹饪锅管理器类，用于管理食物和食谱的加载与初始化
 * 该类负责加载食物数据、食谱数据，并提供相应的管理功能
 */
@Getter
public class CookingPotManager {

    /**
     * 食物项列表，存储所有可用的食物数据
     */
    private final List<FoodItem> foodItems;

    /**
     * 食物项映射表，以ID为键，用于快速查找食物项
     */
    private final HashMap<Integer,FoodItem> foodMap = new HashMap<>();

    /**
     * 食谱列表，存储所有可用的食谱数据
     */
    private final List<Recipe> recipes;

    /**
     * 命名空间键映射表，用于存储各种命名空间键
     */
    private final HashMap<String, NamespacedKey> namespacedKeyMap = new HashMap<>();

    /**
     * JavaPlugin插件实例，提供插件上下文和功能支持
     */
    private final JavaPlugin plugin;
/**
 * 烹饪锅管理器类，用于管理食物和食谱的加载与初始化
 * @param plugin JavaPlugin插件实例，用于提供插件上下文
 */
    public CookingPotManager(JavaPlugin plugin) {
        // 保存插件实例引用
        this.plugin = plugin;
        initMap();

        // 创建食物和食谱的配置加载器
        PluginConfigLoader<FoodItem> foodItemLoader = new PluginConfigLoader<>(plugin);
        PluginConfigLoader<Recipe> recipeLoader = new PluginConfigLoader<>(plugin);

        // 从JSON目录加载食物数据，并设置ID
        AtomicInteger index = new AtomicInteger(0);
        foodItems = foodItemLoader.pluginLoadJsonDirectoryCreates("food", FoodItem.class).stream()
                .peek(foodItem -> foodItem.setId(index.incrementAndGet()))
                .sorted(Comparator.comparingInt(CustomItem::getId))
                .toList();

        plugin.getLogger().info(foodItems.toString());

        // 将食物项存入以ID为键的映射中，便于快速查找
        foodItems.forEach(foodItem -> {
            foodMap.put(foodItem.getId(),foodItem);
        });

        recipes = recipeLoader.pluginLoadJsonDirectoryCreates("recipe", Recipe.class).stream()
                .sorted(Comparator.comparingInt(Recipe::getPriority))
                .toList();
        // 根据优先级对食谱进行排序
        plugin.getLogger().info(recipes.toString());
    }

    private void initMap(){
        namespacedKeyMap.put("FoodItem",new NamespacedKey(plugin, "FoodItem"));
        namespacedKeyMap.put("FoodItemId",new NamespacedKey(plugin,"FoodItemId"));
    }
}
