package org.example.wudu.wdCookingPot;

import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.plugin.java.JavaPlugin;
import org.example.wudu.wdCookingPot.Function.InventoryContentInit;
import org.example.wudu.wdCookingPot.event.CookingPotListener;
import org.example.wudu.wdCookingPot.item.FoodItem;
import org.example.wudu.wdCookingPot.item.FoodItemFactory;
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

        foodItems = foodItemLoader.pluginLoadJsonDirectoryCreates("food", FoodItem.class);
        recipeExamines = recipes = recipeLoader.pluginLoadJsonDirectoryCreates("recipe", Recipe.class);

        getServer().getPluginManager().registerEvents(new CookingPotListener(),this);
        FoodItemFactory.plugin = this;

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
        if (command.getName().equalsIgnoreCase("openCookingPotMenu") && sender instanceof Player){
            Player player = (Player) sender;
            getLogger().info("打开会员制餐厅菜单"+ player.getName());
            player.sendMessage("正在查阅会员制餐厅的菜单");

            openCookingPotGUI(player,gui -> {

                for (int i = 0; i < foodItems.size(); i++) {
                    gui.setItem(i,FoodItemFactory.createFoodItem(foodItems.get(i)));
                }
            });

            return true;
        }

        return false;
    }

    private void openCookingPotGUI(Player player, InventoryContentInit content) {
        // 创建标题为"烹饪锅"的库存界面
        Inventory cookingPotGUI = this.getServer().createInventory(
                player, // 持有者
                54,     // 大小，9的倍数，最多54
                "§6§l会员制餐厅 §7- 选择你的食物" // 库存标题
        );

        // 这里可以添加GUI的具体内容和功能逻辑
        // 例如添加材料槽、结果槽、燃料槽等
        content.initInventory(cookingPotGUI);

        player.openInventory(cookingPotGUI); // 打开界面
    }
}
