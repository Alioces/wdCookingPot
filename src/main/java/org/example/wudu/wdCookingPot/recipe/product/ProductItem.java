package org.example.wudu.wdCookingPot.recipe.product;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.example.wudu.wdCookingPot.item.CustomItem;
@Data
@AllArgsConstructor
public class ProductItem<T extends CustomItem>{

    private Probability succeedProbability;

    private T succeedItem;
}
