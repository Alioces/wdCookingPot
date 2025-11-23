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
    protected int quantity = 1;

    public FoodItem() {

    }

    public FoodItem(String name,double vegetableLevel, double meatLevel, double eggLevel, double monsterLevel, double saturation, double thirst, double heal, int quantity) {
        super.name = name;
        this.vegetableLevel = vegetableLevel;
        this.meatLevel = meatLevel;
        this.eggLevel = eggLevel;
        this.monsterLevel = monsterLevel;
        this.saturation = saturation;
        this.thirst = thirst;
        this.heal = heal;
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "FoodItem{" +
                super.toString() +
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
