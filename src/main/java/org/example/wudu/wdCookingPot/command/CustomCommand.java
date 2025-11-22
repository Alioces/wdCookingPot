package org.example.wudu.wdCookingPot.command;

import com.alibaba.fastjson.JSONValidator;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.example.wudu.wdCookingPot.item.FoodItem;
import org.example.wudu.wdCookingPot.item.FoodItemFactory;
import org.example.wudu.wdCookingPot.page.Page;

import java.util.List;

public class CustomCommand {
    public static JavaPlugin plugin;
    public static boolean getFoodItems(CommandSender sender, List<FoodItem> foodItems) {
        if (sender instanceof Player){
            Player player = (Player) sender;
            plugin.getLogger().info("打开会员制餐厅菜单"+ player.getName());
            player.sendMessage("正在查阅会员制餐厅的菜单");

            Page.openCookingPotGUI(player,  // 创建标题为"烹饪锅"的库存界面
                    plugin.getServer().createInventory(
                            player, // 持有者
                            54,     // 大小，9的倍数，最多54
                            "§6§l会员制餐厅 §7- 选择你的食物" // 库存标题
                    ),gui -> {

                        for (int i = 0; i < foodItems.size(); i++) {
                            gui.setItem(i, FoodItemFactory.createFoodItem(foodItems.get(i)));
                        }
                    });

            return true;
        }
        return false;
    }

    public static boolean openCookingPot(CommandSender sender){
        if (sender instanceof Player){
            Player player = (Player) sender;
            plugin.getLogger().info("打开会员制餐厅菜单"+ player.getName());
            player.sendMessage("正在查阅会员制餐厅的菜单");

            Page.openCookingPotGUI(player,  // 创建标题为"烹饪锅"的库存界面
                    plugin.getServer().createInventory(
                            player, // 持有者
                            27,     // 大小，9的倍数，最多54
                            "烹饪锅"
                    ),gui -> {
                    });

            return true;
        }
        return false;
    }
}
