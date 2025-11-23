package org.example.wudu.wdCookingPot.item.recipe.mutation;

import lombok.Data;
import org.example.wudu.wdCookingPot.item.recipe.Recipe;
import org.example.wudu.wdCookingPot.item.recipe.RecipeSumCondition;
@Data
public class RecipeItem extends Recipe {
    protected RecipeSumCondition foodItems;
}
