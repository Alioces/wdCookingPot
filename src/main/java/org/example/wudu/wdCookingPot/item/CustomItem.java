package org.example.wudu.wdCookingPot.item;

import com.alibaba.fastjson.annotation.JSONPOJOBuilder;
import lombok.Data;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;

@Data
@JSONPOJOBuilder
public class CustomItem {
    protected int id;
    protected String name;
    protected Material material;
    protected NamespacedKey namespaced;
}
