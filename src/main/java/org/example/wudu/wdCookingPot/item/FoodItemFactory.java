package org.example.wudu.wdCookingPot.item;

import net.kyori.adventure.text.Component;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Arrays;

public class FoodItemFactory {

    public static JavaPlugin plugin;
    public static ItemStack createFoodItem(FoodItem foodItem){
        plugin.getLogger().info(foodItem.name + ":" +String.valueOf(foodItem.getMaterial()));
        ItemStack customItem = new ItemStack(foodItem.getMaterial());
        ItemMeta meta = customItem.getItemMeta();

        meta.customName(Component.newline().content(foodItem.name));
        meta.lore(
                Arrays.asList(
                        Component.newline().content("§7蔬菜指数："+ foodItem.vegetableLevel),
                        Component.newline().content("§7肉类指数："+ foodItem.meatLevel),
                        Component.newline().content("§7蛋类指数："+ foodItem.eggLevel),
                        Component.newline().content("§7怪物指数："+ foodItem.monsterLevel),
                        Component.newline().content("§7饱餐指数："+ foodItem.saturation),
                        Component.newline().content("§7解渴指数："+ foodItem.thirst),
                        Component.newline().content("§7治愈指数："+ foodItem.heal)
                )
        );

        PersistentDataContainer pdc = meta.getPersistentDataContainer();
        pdc.set(new NamespacedKey(plugin, FoodItem.class.getName()), PersistentDataType.STRING, foodItem.name);

        customItem.setItemMeta(meta);

        return customItem;
    }
}
