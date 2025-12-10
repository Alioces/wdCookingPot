package org.example.wudu.wdCookingPot.item.recipe.mutation;

import com.alibaba.fastjson2.annotation.JSONField;
import com.alibaba.fastjson2.annotation.JSONType;
import lombok.Data;
import org.example.wudu.wdCookingPot.item.food.FoodItem;
import org.example.wudu.wdCookingPot.item.food.FoodItemConditions;
import org.example.wudu.wdCookingPot.item.recipe.Recipe;
import org.example.wudu.wdCookingPot.item.recipe.RecipeCondition;
import org.example.wudu.wdCookingPot.item.recipe.RecipeType;

import java.util.ArrayList;
import java.util.List;
@Data
public class RecipeItemList extends Recipe implements RecipeCondition {
    protected List<FoodItem> foodItems = new ArrayList<>();
    protected RecipeType type;

    /**
     * 判断给定的食物列表是否能够制作成食谱
     *
     * @param foodItems 食物列表，用于检查是否满足食谱要求
     * @return 如果满足所有食物要求则返回true，否则返回false
     */
    public boolean isMadeRecipe(List<FoodItem> foodItems){
        // 初始化满足条件的食物数量计数器
        int satisfySize = 0;
        // 遍历传入的食物列表
        for(FoodItem foodItem : foodItems){
            // 累加每种食物是否满足制作条件的数量
            satisfySize += isMade(foodItem);
        }
        // 比较满足条件的食物数量是否与食谱所需食物总数相等
        return satisfySize == getFoodConditionAmount();
    }

    /**
     * 获取食物数量或状态的方法
     * 该方法用于返回食物的数量或相关状态信息
     *
     * @return 返回要求食物条件的数量，具体类型取决于实现
     */
    @Override
    public int getFoodConditionAmount() {
        return foodItems.size();
    }

    /**
     * 检查给定的食品项是否满足制作条件
     * @param foodItem 需要检查的食品项
     * @return 返回1表示满足条件，0表示不满足条件
     */
    private int isMade(FoodItem foodItem) {
        int isMade = 0; // 初始化为0，表示默认不满足条件
        // 遍历所有食品项条件
        for(FoodItem foodItemC : foodItems){
            // 将食品项强制转换为食品项条件类型
            FoodItemConditions conditions = new FoodItemConditions(foodItem);
            // 检查当前食品项条件是否满足给定的食品项
            if (conditions.isSatisfy(foodItem)){
                isMade = 1; // 如果满足条件，将isMade设置为1
            }
        }
        return isMade; // 返回检查结果
    }
}
