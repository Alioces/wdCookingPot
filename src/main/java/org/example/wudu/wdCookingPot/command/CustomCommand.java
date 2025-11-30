package org.example.wudu.wdCookingPot.command;

import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.example.wudu.wdCookingPot.Function.ItemMetaInit;
import org.example.wudu.wdCookingPot.item.CustomItem;
import org.example.wudu.wdCookingPot.item.CustomItemFactory;
import org.example.wudu.wdCookingPot.item.food.FoodItem;
import org.example.wudu.wdCookingPot.item.food.FoodItemFactory;
import org.example.wudu.wdCookingPot.page.Page;

import java.util.Arrays;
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
                            gui.setItem(i, FoodItemFactory.createFoodItemStack(foodItems.get(i)));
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
            CustomItem button = new CustomItem();
            button.setMaterial(Material.LIME_WOOL);
            button.setName("煮饭！");

            ItemMetaInit init = (meta) ->{
                // 设置物品的自定义名称
                meta.customName(Component.newline().content(button.getName()));
                // 设置物品的描述信息（Lore），包含各种营养指数
                meta.lore(
                        Arrays.asList(
                                Component.newline().content("§7点击制作你的料理"),
                                Component.newline().content("§4§l§k1§r注意：任何不是食物的物品将会被清除§k1§r"),
                                Component.newline().content("§4§l§k1§r     也许你可以拿这个当一个垃圾桶？§k1§r")
                        )
                );

                return meta;
            };

            Page.openCookingPotGUI(player,  // 创建标题为"烹饪锅"的库存界面
                    plugin.getServer().createInventory(
                            player, // 持有者
                            27,     // 大小，9的倍数，最多54
                            "烹饪锅"
                    ), gui -> {
                        gui.setItem(26, CustomItemFactory.createFoodItem(button, init));
                    });

            return true;
        }
        return false;
    }
}
