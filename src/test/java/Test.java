import org.bukkit.Material;
import org.example.wudu.wdCookingPot.item.food.FoodItem;
import org.example.wudu.wdCookingPot.item.recipe.Recipe;
import org.example.wudu.wdCookingPot.item.recipe.product.Probability;
import org.example.wudu.wdCookingPot.item.recipe.product.ProductItem;
import org.example.wudu.wdCookingPot.utils.ConfigureLoader;
import org.example.wudu.wdCookingPot.utils.PluginConfigLoader;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class Test {
@org.junit.jupiter.api.Test
    void ProbabilityTest(){
        Probability probability = new Probability(10,0);
        for (int i = 0; i < 100; i++) {
            System.out.printf("第 %d 次： %s\n",i,probability.isSucceed());
        }
    }

    @org.junit.jupiter.api.Test
    void JsonToFile(){
        ConfigureLoader<FoodItem> configureLoader = new ConfigureLoader<>();
        configureLoader.setConfigClass(FoodItem.class);
        FoodItem test = new FoodItem();
        test.setEggLevel(10);
        test.setName("培根煎蛋.json");
        test.setHeal(0);
        test.setVegetableLevel(0);
        test.setMeatLevel(0);
        test.setMonsterLevel(0);
        test.setSaturation(10);
        test.setMaterial(Material.APPLE);

        configureLoader.setConfig(test);
        configureLoader.saveToFile(new File("培根煎蛋.json"));
    }
    @org.junit.jupiter.api.Test
    void JsonToFile1(){
        List<FoodItem> foodItems = new ArrayList<>();
        foodItems.add(new FoodItem("食物1",0,0,0,0,0,0,0,0));
        foodItems.add(new FoodItem("食物2",0,0,0,0,0,0,0,0));
        foodItems.add(new FoodItem("食物3",0,0,0,0,0,0,0,0));

        List<ProductItem<FoodItem>> productItems = new ArrayList<>();
        productItems.add(new ProductItem<>(new Probability(),new FoodItem("食物4",0,0,0,0,0,0,0,0)));
        productItems.add(new ProductItem<>(new Probability(),new FoodItem("食物5",0,0,0,0,0,0,0,0)));

        Recipe test = new Recipe();
        test.setFoodItems(foodItems);
        test.setProductItems(productItems);

        ConfigureLoader<Recipe> configureLoader = new ConfigureLoader<>();
        configureLoader.setConfigClass(Recipe.class);
        configureLoader.setConfig(test);
        configureLoader.saveToFile(new File("培根煎蛋配方"));
    }
    @org.junit.jupiter.api.Test
    void FileToJson(){
        ConfigureLoader<FoodItem> configureLoader = new ConfigureLoader<>();
        configureLoader.setConfigClass(FoodItem.class);
        FoodItem foodItem = configureLoader.loadFromFile(new File("item/测试.json"));
        System.out.println(foodItem.getMaterial());
    }
    @org.junit.jupiter.api.Test
    void JsonFileToList(){
        PluginConfigLoader<FoodItem> foodItemLoader = new PluginConfigLoader<>(null);
        List<FoodItem> fooditems = foodItemLoader.loadJsonDirectoryCreates(new File("item"), FoodItem.class);
        System.out.println(fooditems);
    }
}
