package org.example.wudu.wdCookingPot.item;

import net.kyori.adventure.text.Component;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.java.JavaPlugin;
import org.example.wudu.wdCookingPot.CookingPotManager;

import java.util.Arrays;

public class FoodItemFactory {

    public static CookingPotManager manager;
    public static ItemStack createFoodItem(FoodItem foodItem){
        manager.getPlugin().getLogger().info(foodItem.name + ":" + foodItem.getMaterial());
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
        pdc.set(manager.getNamespacedKeyMap().get("FoodItem"), PersistentDataType.STRING, foodItem.name);
        pdc.set(manager.getNamespacedKeyMap().get("FoodItem_Id"),PersistentDataType.INTEGER, foodItem.id);

        customItem.setItemMeta(meta);

        return customItem;
    }
}
