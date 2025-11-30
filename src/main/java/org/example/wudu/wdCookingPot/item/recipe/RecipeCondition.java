package org.example.wudu.wdCookingPot.item.recipe;

import org.example.wudu.wdCookingPot.item.food.FoodItem;

import java.util.List;

public interface RecipeCondition {
    /**
     * 判断给定的食物列表是否能够制作成食谱
     * 这是一个接口方法，用于检查提供的食物材料是否符合制作特定食谱的条件
     *
     * @param foodItems 食物列表，用于检查是否满足食谱要求
     *                   这是一个包含FoodItem对象的列表，代表用户当前拥有的食物材料
     * @return 如果满足所有食物要求则返回true，否则返回false
     *         返回值表示是否可以使用提供的食物材料成功制作该食谱
     */
    boolean isMadeRecipe(List<FoodItem> foodItems); // 判断食物材料是否符合制作条件的方法

/**
 * 获取食物数量或状态的方法
 * 该方法用于返回食物的数量或相关状态信息
 *
 * @return 返回要求食物条件的数量，具体类型取决于实现
 */
    int getFoodConditionAmount();
}
