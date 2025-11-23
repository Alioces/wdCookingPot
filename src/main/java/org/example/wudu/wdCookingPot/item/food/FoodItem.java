package org.example.wudu.wdCookingPot.item.food;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.example.wudu.wdCookingPot.item.CustomItem;

/**
 * FoodItem类，继承自CustomItem类，表示食物物品
 * 使用@Data注解，这是Lombok库提供的注解，用于自动生成getter、setter、toString等方法
 */
@Data
@AllArgsConstructor
public class FoodItem extends CustomItem {
    protected double vegetableLevel;   // 蔬菜含量，表示食物中蔬菜成分的比例
    protected double meatLevel;       // 肉类含量，表示食物中肉类成分的比例
    protected double eggLevel;        // 蛋类含量，表示食物中蛋类成分的比例
    protected double monsterLevel;    // 怪物材料含量，表示食物中怪物材料成分的比例
    protected double waterLevel;    // 水分含量，表示食物中水成分的比例

    protected double saturation;      // 饱食度，表示食物能提供的饱腹感程度
    protected double thirst;          // 解渴度，表示食物能缓解口渴的程度
    protected double heal;            // 回复量，表示食物能恢复的生命值
    protected int quantity = 1;       // 数量，默认值为1

    /**
     * 无参构造方法，用于创建FoodItem实例时不设置属性值
     */
    public FoodItem() {

    }

    /**
     * 带参数的构造方法，用于创建FoodItem实例时设置所有属性值
     * @param name 食物名称
     * @param vegetableLevel 蔬菜含量
     * @param meatLevel 肉类含量
     * @param eggLevel 蛋类含量
     * @param monsterLevel 怪物材料含量
     * @param saturation 饱食度
     * @param thirst 解渴度
     * @param heal 回复量
     * @param quantity 数量
     */
    public FoodItem(String name,double vegetableLevel, double meatLevel, double eggLevel, double monsterLevel, double saturation, double thirst, double heal, int quantity) {
        super.name = name;            // 调用父类的name属性
        this.vegetableLevel = vegetableLevel;  // 设置蔬菜含量
        this.meatLevel = meatLevel;            // 设置肉类含量
        this.eggLevel = eggLevel;              // 设置蛋类含量
        this.monsterLevel = monsterLevel;      // 设置怪物材料含量
        this.saturation = saturation;          // 设置饱食度
        this.thirst = thirst;                  // 设置解渴度
        this.heal = heal;                      // 设置回复量
        this.quantity = quantity;              // 设置数量
    }

    /**
     * 重写toString方法，返回FoodItem对象的字符串表示
     * @return 包含所有属性值的字符串
     */
    @Override
    public String toString() {
        return "FoodItem{" +
                super.toString() +             // 调用父类的toString方法
                "vegetableLevel=" + vegetableLevel +
                ", meatLevel=" + meatLevel +
                ", eggLevel=" + eggLevel +
                ", monsterLevel=" + monsterLevel +
                ", saturation=" + saturation +
                ", thirst=" + thirst +
                ", heal=" + heal +
                ", quantity=" + quantity +
                ", name='" + name + '\'' +
                ", material=" + material +
                ", namespaced=" + namespaced +
                '}';
    }
}
