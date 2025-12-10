package org.example.wudu.wdCookingPot.item.food;

import com.alibaba.fastjson.parser.ParserConfig;
import lombok.Data;
import org.bukkit.plugin.java.JavaPlugin;
import org.example.wudu.wdCookingPot.item.CustomItem;
import org.example.wudu.wdCookingPot.item.recipe.Recipe;
import org.example.wudu.wdCookingPot.item.recipe.RecipeCondition;
import org.example.wudu.wdCookingPot.item.recipe.RecipeConditionDeserializer;
import org.example.wudu.wdCookingPot.utils.loader.ConfigureLoader;
import org.example.wudu.wdCookingPot.utils.loader.PluginConfigLoader;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Data
public class FoodManager {

    /**
     * 食物项列表，存储所有可用的食物数据
     */
    private final List<FoodItem> foodItems;

    /**
     * 食物项映射表，以ID为键，用于快速查找食物项
     */
    private final HashMap<Integer,FoodItem> foodMap = new HashMap<>();

    private final HashMap<String,Integer> foodNameToIdMap = new HashMap<>();

    /**
     * 食谱列表，存储所有可用的食谱数据
     */
    private final List<Recipe> recipes;

    private final JavaPlugin plugin;

    public FoodManager(JavaPlugin plugin) {
        this.plugin = plugin;
        // 创建食物和食谱的配置加载器
        PluginConfigLoader<FoodItem> foodItemLoader = new PluginConfigLoader<>(plugin);
        PluginConfigLoader<Recipe> recipeLoader = new PluginConfigLoader<>(plugin);

        // 从JSON目录加载食物数据，并设置ID
        AtomicInteger index = new AtomicInteger(0);
        foodItems = foodItemLoader.pluginLoadJsonDirectoryCreates("food", FoodItem.class).stream()
                .peek(foodItem -> {
                    foodItem.setId(index.incrementAndGet());
                })
                .sorted(Comparator.comparingInt(CustomItem::getId))
                .toList();

        plugin.getLogger().info(foodItems.toString());

        // 将食物项存入映射中，便于快速查找
        foodItems.forEach(foodItem -> {
            foodMap.put(foodItem.getId(), foodItem);
            foodNameToIdMap.put(foodItem.getName(),foodItem.getId());
        });

        recipes = recipeLoader.pluginLoadJsonDirectoryCreates("recipe", Recipe.class).stream()
                .sorted(Comparator.comparingInt(Recipe::getPriority))
                .toList();
        // 根据优先级对食谱进行排序
        plugin.getLogger().info(recipes.toString());
    }
}
