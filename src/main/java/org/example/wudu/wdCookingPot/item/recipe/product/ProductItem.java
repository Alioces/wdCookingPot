package org.example.wudu.wdCookingPot.item.recipe.product;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.example.wudu.wdCookingPot.item.CustomItem;
/**
 * 泛型类 ProductItem，表示一个产品项
 * @param <T> 泛型参数，必须继承自 CustomItem 类
 */
@Data
@AllArgsConstructor
public class ProductItem<T extends CustomItem>{

    // 成功概率，用于表示获取该产品项的成功率
    private Probability succeedProbability;

    // 成功时获得的产品项，类型为泛型 T，必须继承自 CustomItem
    private T succeedItem;
}
