package org.example.wudu.wdCookingPot.recipe;

import lombok.Data;
import org.example.wudu.wdCookingPot.item.FoodItem;
import org.example.wudu.wdCookingPot.item.FoodItemConditions;
import org.example.wudu.wdCookingPot.recipe.product.ProductItem;

import java.util.List;

/**
 * 表示一个配方类，用于存储食品项和产品项的集合
 */
@Data
public class Recipe {

    // 食品项列表，存储集合
    protected List<FoodItem> foodItems;
    // 产品项列表，存储集合
    protected List<ProductItem<FoodItem>> productItems;
    // 生产所需的时间，单位为秒
    protected double productTime;
    // 配方的优先级，数值越大优先级越高
    protected int priority;
}
