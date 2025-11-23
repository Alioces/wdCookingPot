package org.example.wudu.wdCookingPot.item.recipe;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.JSONToken;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import org.example.wudu.wdCookingPot.item.recipe.mutation.RecipeItemList;
import org.example.wudu.wdCookingPot.item.recipe.mutation.RecipeItemSum;

import java.lang.reflect.Type;

public class RecipeConditionDeserializer implements ObjectDeserializer {

    @Override
    @SuppressWarnings("unchecked")
    public <T> T deserialze(DefaultJSONParser parsers, Type type, Object o) {
        JSONObject jsonObject = parsers.parseObject();

        RecipeCondition condition = defaultBuilt(jsonObject);

        if (jsonObject.getString("type").toUpperCase().equals(RecipeType.SUM.toString())) {
            condition = JSON.parseObject(jsonObject.toString(),RecipeItemSum.class);
        }

        return (T) condition;
    }

    @Override
    public int getFastMatchToken() {
        return 0;
    }

    private RecipeItemList defaultBuilt(JSONObject jsonObject){
        return JSON.parseObject(jsonObject.toString(),RecipeItemList.class);
    }
}
