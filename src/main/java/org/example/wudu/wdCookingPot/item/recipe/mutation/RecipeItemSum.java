package org.example.wudu.wdCookingPot.item.recipe.mutation;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;
import org.example.wudu.wdCookingPot.item.food.FoodItem;
import org.example.wudu.wdCookingPot.item.food.FoodItemConditions;
import org.example.wudu.wdCookingPot.item.recipe.RecipeCondition;
import org.example.wudu.wdCookingPot.item.recipe.RecipeType;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

import static org.example.wudu.wdCookingPot.item.food.FoodItemConditions.absoluteComparison;

/**
 * 食谱项目汇总类，实现了RecipeCondition接口
 * 用于表示一种食谱的配料要求及其判断逻辑
 */
@Data
public class RecipeItemSum implements RecipeCondition {
    protected RecipeType type;  // 食谱类型
    // 食物名称列表
    private List<String> names = new ArrayList<>();


    // 各种食材的等级要求
    @JSONField(defaultValue = "0")
    private double eggLevel;        // 蛋类食材等级
    @JSONField(defaultValue = "0")
    private double meatLevel;        // 肉类食材等级
    @JSONField(defaultValue = "0")
    private double monsterLevel;     // 怪物食材等级
    @JSONField(defaultValue = "0")
    private double waterLevel;       // 水产食材等级
    @JSONField(defaultValue = "0")
    private double vegetableLevel;   // 蔬菜食材等级
    private int amount = 4;            // 默认最多食材属性统计数量

    /**
     * 判断给定的食物列表是否能够制作成食谱
     * @param foodItems 食物列表，用于检查是否满足食谱要求
     * @return 如果满足所有食物要求则返回true，否则返回false
     */
    @Override
    public boolean isMadeRecipe(List<FoodItem> foodItems) {
        // 检查食物数量是否符合要求
        if (foodItems.size() != getFoodConditionAmount()){
            return false;
        }

        // 使用原子计数器统计符合名称要求的食物种类数
        AtomicInteger isMade = new AtomicInteger();
        names.forEach(n ->{
            // 统计名称匹配的食物数量
            long count = foodItems.stream()
                    .filter(foodItem -> foodItem.getName().equals(n))
                    .count();
            // 如果存在匹配的食物，增加计数器
            if(count > 0){
                isMade.incrementAndGet();
            }
        });

        // 如果所有名称要求都满足，直接返回true
        if (isMade.get() == names.size()){
            return true;
        }

        // 合并所有食物的属性值
        FoodItem foodItemSum = foodItems.stream()
                .reduce((foodItem, foodItem2) -> {
                    // 累加各种食材的等级值
                    foodItem.setWaterLevel(foodItem.getWaterLevel() + foodItem2.getWaterLevel());
                    foodItem.setEggLevel(foodItem.getEggLevel() + foodItem2.getEggLevel());
                    foodItem.setMeatLevel(foodItem.getMeatLevel() + foodItem2.getMeatLevel());
                    foodItem.setMonsterLevel(foodItem.getMonsterLevel() + foodItem2.getMeatLevel());
                    foodItem.setVegetableLevel(foodItem.getVegetableLevel() + foodItem2.getVegetableLevel());
                    return foodItem;
                })
                .get();

        // 检查所有食材等级是否符合要求
        return absoluteComparison(vegetableLevel,foodItemSum.getVegetableLevel()) &&
                absoluteComparison(meatLevel,foodItemSum.getMeatLevel()) &&
                absoluteComparison(eggLevel,foodItemSum.getEggLevel()) &&
                absoluteComparison(waterLevel,foodItemSum.getWaterLevel()) &&
                absoluteComparison(monsterLevel,foodItemSum.getMonsterLevel());
    }

    /**
     * 获取食物数量或状态的方法
     * 该方法用于返回食物的数量或相关状态信息
     *
     * @return 返回要求食物条件的数量，具体类型取决于实现
     */
    @Override
    public int getFoodConditionAmount() {
        return this.amount;
    }
}
