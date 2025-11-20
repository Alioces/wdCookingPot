package org.example.wudu.wdCookingPot;

import org.bukkit.plugin.java.JavaPlugin;
import org.example.wudu.wdCookingPot.event.CookingPotListener;
import org.example.wudu.wdCookingPot.item.FoodItem;
import org.example.wudu.wdCookingPot.recipe.Recipe;
import org.example.wudu.wdCookingPot.utils.PluginConfigLoader;

import java.util.List;

public final class WdCookingPot extends JavaPlugin {

    private List<FoodItem> foodItems;

    private List<Recipe> recipes;

    private List<?> recipeExamines;

    @Override
    public void onLoad() {

    }

    @Override
    public void onEnable() {
        // Plugin startup logic
        PluginConfigLoader<FoodItem> foodItemLoader = new PluginConfigLoader<>(this);
        PluginConfigLoader<Recipe> recipeLoader = new PluginConfigLoader<>(this);

        foodItems = foodItemLoader.LoadJsonDirectoryCreates("food", FoodItem.class);
        recipeExamines = recipes = recipeLoader.LoadJsonDirectoryCreates("recipe", Recipe.class);

        getServer().getPluginManager().registerEvents(new CookingPotListener(),this);
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
