package org.example.wudu.wdCookingPot.item.recipe.mutation;

import com.alibaba.fastjson2.annotation.JSONType;
import lombok.Data;
import org.example.wudu.wdCookingPot.item.food.FoodItem;
import org.example.wudu.wdCookingPot.item.recipe.RecipeCondition;
import org.example.wudu.wdCookingPot.item.recipe.RecipeType;

import java.util.List;

@Data
public class RecipeItemSum implements RecipeCondition {
    protected RecipeType type;
    private List<String> names;
    private double eggLevel;
    private double meatLevel;
    private double monsterLevel;
    private double waterLevel;
    private double vegetableLevel;

    /**
     * 判断给定的食物列表是否能够制作成食谱
     * @param foodItems 食物列表，用于检查是否满足食谱要求
     * @return 如果满足所有食物要求则返回true，否则返回false
     */
    @Override
    public boolean isMadeRecipe(List<FoodItem> foodItems) {
        return false;
    }
}
