package org.example.wudu.wdCookingPot.Function;

import org.example.wudu.wdCookingPot.item.food.FoodItem;

@FunctionalInterface
public interface FoodItemTreatment {

    FoodItem treatment(FoodItem foodItem);
}
