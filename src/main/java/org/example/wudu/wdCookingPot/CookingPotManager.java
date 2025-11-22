package org.example.wudu.wdCookingPot;

import lombok.Data;
import lombok.Getter;
import org.bukkit.NamespacedKey;
import org.bukkit.plugin.java.JavaPlugin;
import org.example.wudu.wdCookingPot.item.CustomItem;
import org.example.wudu.wdCookingPot.item.FoodItem;
import org.example.wudu.wdCookingPot.recipe.Recipe;
import org.example.wudu.wdCookingPot.utils.PluginConfigLoader;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
@Getter
public class CookingPotManager {

    private final List<FoodItem> foodItems;

    private final HashMap<Integer,FoodItem> foodMap = new HashMap<>();

    private final List<Recipe> recipes;

    private final List<?> recipeExamines;

    private final HashMap<String, NamespacedKey> namespacedKeyMap = new HashMap<>();

    private final JavaPlugin plugin;
    public CookingPotManager(JavaPlugin plugin) {
        this.plugin = plugin;
        PluginConfigLoader<FoodItem> foodItemLoader = new PluginConfigLoader<>(plugin);
        PluginConfigLoader<Recipe> recipeLoader = new PluginConfigLoader<>(plugin);

        foodItems = foodItemLoader.pluginLoadJsonDirectoryCreates("food", FoodItem.class);
        for (int i = 0; i < foodItems.size(); i++) {
            foodItems.get(i).setId(i + 1);
        }
        foodItems.sort(Comparator.comparingInt(CustomItem::getId));
        foodItems.forEach(foodItem -> {
            foodMap.put(foodItem.getId(),foodItem);
        });

        recipes = recipeLoader.pluginLoadJsonDirectoryCreates("recipe", Recipe.class);
        recipes.sort(Comparator.comparingInt(Recipe::getPriority));
        recipeExamines = recipes;
    }

    private void initMap(){
        namespacedKeyMap.put("FoodItem",new NamespacedKey(plugin, "FoodItem"));
        namespacedKeyMap.put("FoodItem_Id",new NamespacedKey(plugin,"FoodItem_Id"));
    }
}
