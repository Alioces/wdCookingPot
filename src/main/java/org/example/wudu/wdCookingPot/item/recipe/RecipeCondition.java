package org.example.wudu.wdCookingPot.item.recipe;

import org.example.wudu.wdCookingPot.item.food.FoodItem;

import java.util.List;

public interface RecipeCondition {
    /**
     * 判断给定的食物列表是否能够制作成食谱
     *
     * @param foodItems 食物列表，用于检查是否满足食谱要求
     * @return 如果满足所有食物要求则返回true，否则返回false
     */
    boolean isMadeRecipe(List<FoodItem> foodItems);
}
