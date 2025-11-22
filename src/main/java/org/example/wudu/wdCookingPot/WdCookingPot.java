package org.example.wudu.wdCookingPot;

import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.plugin.java.JavaPlugin;
import org.checkerframework.checker.units.qual.C;
import org.example.wudu.wdCookingPot.Function.InventoryContentInit;
import org.example.wudu.wdCookingPot.command.CustomCommand;
import org.example.wudu.wdCookingPot.event.CookingPotListener;
import org.example.wudu.wdCookingPot.item.FoodItem;
import org.example.wudu.wdCookingPot.item.FoodItemFactory;
import org.example.wudu.wdCookingPot.page.Page;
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
        CookingPotManager cookingPotManager = new CookingPotManager(this);
        foodItems = cookingPotManager.getFoodItems();
        recipes = cookingPotManager.getRecipes();
        recipeExamines = cookingPotManager.getRecipeExamines();

        getServer().getPluginManager().registerEvents(new CookingPotListener(cookingPotManager),this);
        FoodItemFactory.manager = cookingPotManager;

        getLogger().info("烹饪锅加载成功");
        getLogger().info(foodItems.toString());
        getLogger().info(recipes.toString());
        getLogger().info(recipeExamines.toString());
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        boolean isCommandSucceed = false;
        switch (command.getName()){
            case "openCookingPotMenu":
                return CustomCommand.getFoodItems(sender, foodItems);
            case "openCookingPot" :
                return CustomCommand.openCookingPot(sender);
        }
        return false;
    }
}
