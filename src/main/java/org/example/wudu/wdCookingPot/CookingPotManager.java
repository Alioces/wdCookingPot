package org.example.wudu.wdCookingPot;

import lombok.Getter;
import org.bukkit.NamespacedKey;
import org.bukkit.plugin.java.JavaPlugin;
import org.example.wudu.wdCookingPot.item.CustomItem;
import org.example.wudu.wdCookingPot.item.CustomItemFactory;
import org.example.wudu.wdCookingPot.item.food.FoodItem;
import org.example.wudu.wdCookingPot.item.food.FoodItemFactory;
import org.example.wudu.wdCookingPot.item.food.FoodManager;
import org.example.wudu.wdCookingPot.item.recipe.Recipe;
import org.example.wudu.wdCookingPot.utils.loader.PluginConfigLoader;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * 烹饪锅管理器类，用于管理食物和食谱的加载与初始化
 * 该类负责加载食物数据、食谱数据，并提供相应的管理功能
 */
@Getter
public class CookingPotManager {

    /**
     * 命名空间键映射表，用于存储各种命名空间键
     */
    private final HashMap<String, NamespacedKey> namespacedKeyMap = new HashMap<>();

    private final FoodManager foodManager;
    /**
     * JavaPlugin插件实例，提供插件上下文和功能支持
     */
    private final JavaPlugin plugin;
/**
 * 烹饪锅管理器类，用于管理食物和食谱的加载与初始化
 * @param plugin JavaPlugin插件实例，用于提供插件上下文
 */
    public CookingPotManager(JavaPlugin plugin) {
        // 保存插件实例引用
        this.plugin = plugin;
        this.foodManager = new FoodManager(plugin);

        initMap();

        // 设置食物项目工厂的管理器实例
        FoodItemFactory.manager = this;
        CustomItemFactory.manager = this;
    }

    private void initMap(){
        namespacedKeyMap.put("FoodItem",new NamespacedKey(plugin, "FoodItem"));
        namespacedKeyMap.put("FoodItemId",new NamespacedKey(plugin,"FoodItemId"));
    }
}
