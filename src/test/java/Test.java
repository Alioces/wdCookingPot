import com.alibaba.fastjson.parser.ParserConfig;
import org.bukkit.Material;
import org.example.wudu.wdCookingPot.item.food.FoodItem;
import org.example.wudu.wdCookingPot.item.recipe.Recipe;
import org.example.wudu.wdCookingPot.item.recipe.RecipeCondition;
import org.example.wudu.wdCookingPot.item.recipe.RecipeConditionDeserializer;
import org.example.wudu.wdCookingPot.item.recipe.product.Probability;
import org.example.wudu.wdCookingPot.utils.loader.ConfigureLoader;
import org.example.wudu.wdCookingPot.utils.loader.PluginConfigLoader;

import java.io.File;
import java.util.List;

public class Test {

    @org.junit.jupiter.api.Test
    void readerJSON(){
        ConfigureLoader<Recipe> configureLoader = new ConfigureLoader<>();
        configureLoader.setConfigClass(Recipe.class);
        Recipe recipe = configureLoader.loadFromFile(new File("item/recipe/培根煎蛋配方.json"));
        System.out.println(recipe);
    }
}
