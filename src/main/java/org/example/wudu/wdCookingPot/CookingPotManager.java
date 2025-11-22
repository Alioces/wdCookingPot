package org.example.wudu.wdCookingPot;

import lombok.Data;
import lombok.Getter;
import org.bukkit.plugin.java.JavaPlugin;
import org.example.wudu.wdCookingPot.item.FoodItem;
import org.example.wudu.wdCookingPot.recipe.Recipe;
import org.example.wudu.wdCookingPot.utils.PluginConfigLoader;

import java.util.List;
@Getter
public class CookingPotManager {

    private List<FoodItem> foodItems;

    private List<Recipe> recipes;

    private List<?> recipeExamines;

    public CookingPotManager(JavaPlugin plugin) {
        PluginConfigLoader<FoodItem> foodItemLoader = new PluginConfigLoader<>(plugin);
        PluginConfigLoader<Recipe> recipeLoader = new PluginConfigLoader<>(plugin);

        foodItems = foodItemLoader.pluginLoadJsonDirectoryCreates("food", FoodItem.class);
        recipeExamines = recipes = recipeLoader.pluginLoadJsonDirectoryCreates("recipe", Recipe.class);
    }
}
