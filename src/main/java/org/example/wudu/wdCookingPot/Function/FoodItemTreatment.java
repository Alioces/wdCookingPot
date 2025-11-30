package org.example.wudu.wdCookingPot.Function;

import org.example.wudu.wdCookingPot.item.food.FoodItem;

/**
 * 功能性接口，用于定义食品处理的方法
 * 该接口使用@FunctionalInterface注解，表明它是一个函数式接口
 * 函数式接口中只能有一个抽象方法
 */
@FunctionalInterface
public interface FoodItemTreatment {

    /**
     * 处理食品项的方法
     * @param foodItem 需要处理的食品项对象
     * @return 返回处理后的食品项对象
     */
    FoodItem treatment(FoodItem foodItem);
}
