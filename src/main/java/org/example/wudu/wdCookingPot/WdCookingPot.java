package org.example.wudu.wdCookingPot;

import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.plugin.java.JavaPlugin;
import org.example.wudu.wdCookingPot.command.CustomCommand;
import org.example.wudu.wdCookingPot.event.CookingPotListener;
import org.example.wudu.wdCookingPot.item.CustomItemFactory;
import org.example.wudu.wdCookingPot.item.food.FoodItem;
import org.example.wudu.wdCookingPot.item.food.FoodItemFactory;
import org.example.wudu.wdCookingPot.item.recipe.Recipe;

import java.util.List;

/**
 * 烹饪锅插件的主类，继承自JavaPlugin
 * 作为插件的核心类，负责插件的加载、启用、禁用以及命令处理
 */
public final class WdCookingPot extends JavaPlugin {

    // 存储食物项目的列表
    private List<FoodItem> foodItems;

    // 存储食谱的列表
    private List<Recipe> recipes;

    /**
     * 插件加载时调用
     * 通常用于执行一些初始化前的准备工作
     */
    @Override
    public void onLoad() {

    }

    /**
     * 插件启用时调用
     * 初始化烹饪锅管理器，注册事件监听器，设置管理器实例，并记录日志信息
     */
    @Override
    public void onEnable() {
        // Plugin startup logic
        // 创建烹饪锅管理器实例
        CookingPotManager cookingPotManager = new CookingPotManager(this);
        // 获取并设置食物项目列表
        foodItems = cookingPotManager.getFoodItems();
        // 获取并设置食谱列表
        recipes = cookingPotManager.getRecipes();

        // 注册烹饪锅事件监听器
        getServer().getPluginManager().registerEvents(new CookingPotListener(cookingPotManager),this);
        // 设置食物项目工厂的管理器实例
        FoodItemFactory.manager = cookingPotManager;
        CustomItemFactory.manager = cookingPotManager;

        // 输出插件加载成功的日志
        getLogger().info("烹饪锅加载成功");
        // 输出食物项目列表的日志
        getLogger().info(cookingPotManager.getFoodMap().toString());
        // 输出食谱列表的日志
        getLogger().info(recipes.toString());
    }

    /**
     * 插件禁用时调用
     * 通常用于执行一些清理工作
     */
    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }

    /**
     * 处理玩家命令
     * 根据不同的命令名称执行相应的操作
     * @param sender 命令发送者
     * @param command 执行的命令
     * @param label 命令标签
     * @param args 命令参数
     * @return 命令是否执行成功
     */
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        boolean isCommandSucceed = false;
        CustomCommand.plugin = this;
        // 根据命令名称进行不同的处理
        switch (command.getName()){
            // 处理打开烹饪锅菜单的命令
            case "openCookingPotMenu":
                return CustomCommand.getFoodItems(sender, foodItems);
            // 处理打开烹饪锅的命令
            case "openCookingPot" :
                return CustomCommand.openCookingPot(sender);
        }
        return false;
    }
}
