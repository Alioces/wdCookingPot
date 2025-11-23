package org.example.wudu.wdCookingPot.item;

import com.alibaba.fastjson.annotation.JSONPOJOBuilder;
import lombok.Data;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;

/**
 * CustomItem类，表示一个自定义物品
 * 使用了Lombok的@Data注解自动生成getter、setter等方法
 * 使用了@JSONPOJOBuilder注解支持JSON序列化/反序列化
 */
@Data
@JSONPOJOBuilder
public class CustomItem {
    protected int id;            // 物品的唯一标识符ID
    protected String name;        // 物品的名称
    protected Material material;  // 物品的材质类型
    protected NamespacedKey namespaced;  // 物品的命名空间键，用于唯一标识物品
}
