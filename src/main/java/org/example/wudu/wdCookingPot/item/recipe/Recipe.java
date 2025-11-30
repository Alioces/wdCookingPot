package org.example.wudu.wdCookingPot.item.recipe;

import com.alibaba.fastjson2.annotation.JSONField;
import com.alibaba.fastjson2.annotation.JSONType;
import lombok.Data;
import org.example.wudu.wdCookingPot.item.food.FoodItem;
import org.example.wudu.wdCookingPot.item.recipe.mutation.RecipeItemList;
import org.example.wudu.wdCookingPot.item.recipe.mutation.RecipeItemSum;
import org.example.wudu.wdCookingPot.item.recipe.product.ProductItem;

import java.util.ArrayList;
import java.util.List;

/**
 * 表示一个配方类，用于存储食品项和产品项的集合
 */
@Data

public class Recipe {
    @JSONField(deserializeUsing = RecipeConditionDeserializer.class)
    protected RecipeCondition foodCondition;
    // 产品项列表，存储集合
    protected List<ProductItem<FoodItem>> productItems = new ArrayList<>();
    // 生产所需的时间，单位为秒
    @JSONField(defaultValue = "0")
    protected double productTime;
    // 配方的优先级，数值越大优先级越高
    @JSONField(defaultValue = "0")
    protected int priority;

    /**
     * 制作食品方法
     * 通过流式处理筛选出制作成功的食品项
     * @return 返回制作成功的食品项列表
     */
    public List<FoodItem> makeFood(){
        // 使用父类的productItems流式处理
        return productItems.stream()
                // 筛选出制作成功的食品项
                .filter(productItem -> productItem.getSucceedProbability().isSucceed())
                // 将 ProductItem 映射为对应的FoodItem
                .map(ProductItem::getSucceedItem)
                // 将流转换为List集合
                .toList();
    }

    @Override
    public String toString() {
        return "Recipe{" +
                foodCondition +
                ", foodCondition=" + foodCondition +
                ", productItems=" + productItems +
                ", productTime=" + productTime +
                ", priority=" + priority +
                '}';
    }
}
