package org.example.wudu.wdCookingPot.item.food;

/**
 * FoodItemConditions类继承自FoodItem类，用于判断食物项是否满足特定条件
 */
public class FoodItemConditions extends FoodItem{
    public FoodItemConditions(FoodItem foodItem) {
        super(foodItem);
    }

    /**
 * 判断当前食物项是否满足指定食物项的条件
 * @param foodItem 需要比较的食物项对象
 * @return 如果满足条件返回true，否则返回false
 */
    public boolean isSatisfy(FoodItem foodItem){
    // 首先比较食物名称是否相同，如果相同直接返回true
        if (super.name.equals(foodItem.getName())){
            return true;
        }
    // 如果名称不同，则比较各个成分等级是否绝对相等
    // 包括蔬菜等级、肉类等级、蛋类等级和怪物等级的比较
        return absoluteComparison(super.vegetableLevel,foodItem.getVegetableLevel()) &&
                absoluteComparison(super.meatLevel,foodItem.getMeatLevel()) &&
                absoluteComparison(super.eggLevel,foodItem.getEggLevel()) &&
                absoluteComparison(super.waterLevel,foodItem.getWaterLevel()) &&
                absoluteComparison(super.monsterLevel,foodItem.getMonsterLevel());
    }

/**
 * 进行绝对值比较的方法
 * @param absV 比较的基准值，可以是正数或负数
 * @param v 需要比较的值
 * @return 如果absV为正数，判断v是否大于等于absV；如果absV为负数，判断v是否小于等于-absV
 */
    public static boolean absoluteComparison(double absV,double v){
        return absV >= 0 ? v >= absV : -absV >= v;  // 使用三元运算符进行条件判断
    }
}
