package org.example.wudu.wdCookingPot.item.recipe;

import lombok.Data;

import java.util.List;

@Data
public class RecipeSumCondition {
    private List<String> names;
    private List<Integer> eggLevel;
    private List<Integer> meatLevel;
    private List<Integer> monsterLevel;
    private List<Integer> waterLevel;
}
