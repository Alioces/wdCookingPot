package org.example.wudu.wdCookingPot.recipe;

import org.example.wudu.wdCookingPot.item.FoodItem;
import org.example.wudu.wdCookingPot.item.FoodItemConditions;
import org.example.wudu.wdCookingPot.recipe.product.ProductItem;

import java.util.LinkedList;
import java.util.List;

/**
 * RecipeExamine类继承自Recipe类，用于检查和制作食品
 */
public class RecipeExamine extends Recipe{

/**
 * 制作食品方法
 * 通过流式处理筛选出制作成功的食品项
 * @return 返回制作成功的食品项列表
 */
    public List<FoodItem> makeFood(){
        // 使用父类的productItems流式处理
        return super.productItems.stream()
                // 筛选出制作成功的食品项
                .filter(productItem -> productItem.getSucceedProbability().isSucceed())
                // 将 ProductItem 映射为对应的FoodItem
                .map(ProductItem::getSucceedItem)
                // 将流转换为List集合
                .toList();
    }
    
/**
 * 判断给定的食物列表是否能够制作成食谱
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
        return satisfySize == super.foodItems.size();
    }

/**
 * 检查给定的食品项是否满足制作条件
 * @param foodItem 需要检查的食品项
 * @return 返回1表示满足条件，0表示不满足条件
 */
    private int isMade(FoodItem foodItem) {
        int isMade = 0; // 初始化为0，表示默认不满足条件
        // 遍历所有食品项条件
        for(FoodItem foodItemC : super.foodItems){
            // 将食品项强制转换为食品项条件类型
            FoodItemConditions conditions = (FoodItemConditions) foodItemC;
            // 检查当前食品项条件是否满足给定的食品项
            if (conditions.isSatisfy(foodItem)){
                isMade = 1; // 如果满足条件，将isMade设置为1
            }
        }
        return isMade; // 返回检查结果
    }

}
