package org.example.wudu.wdCookingPot.item;

import com.alibaba.fastjson.annotation.JSONPOJOBuilder;
import com.alibaba.fastjson2.annotation.JSONField;
import com.google.common.base.Strings;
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
    @JSONField(defaultValue = "APPLE")
    protected Material material;  // 物品的材质类型
    protected NamespacedKey namespaced;  // 物品的命名空间键，用于唯一标识物品
    protected int quantity = 1;       // 数量，默认值为1

/**
 * 自定义项目类的构造函数
 * 该构造函数用于初始化自定义项目的实例
 * 这是一个无参构造函数，当创建CustomItem对象时不传递任何参数
 */
    public CustomItem() {
    // 构造函数体为空，使用默认初始化
    }

    /**
     * 深复制构造函数
     * @param other 要复制的CustomItem对象
     */
    public CustomItem(CustomItem other) {
        this.id = other.id;
        this.name = other.name;
        this.material = other.material;
        this.namespaced = other.namespaced;
        this.quantity = other.quantity;
    }
}
