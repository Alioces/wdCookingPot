package org.example.wudu.wdCookingPot.utils;

import lombok.Getter;
import lombok.Setter;
import org.bukkit.plugin.java.JavaPlugin;
import org.example.wudu.wdCookingPot.item.CustomItem;
import org.example.wudu.wdCookingPot.item.FoodItem;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class PluginConfigLoader<T>{
    private static final String PACKAGE = "org.example.wudu.wdCookingPot";
    private JavaPlugin plugin;
    private ConfigureLoader<T> configureLoader = new ConfigureLoader();


    public PluginConfigLoader(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    public List<T> LoadJsonDirectoryCreates(String directoryName,Class<? extends T> configClass){
        return LoadJsonDirectoryCreates(new File(plugin.getDataFolder(),directoryName),configClass);
    }

    public List<T> LoadJsonDirectoryCreates(File directory,Class<? extends T> configClass){
        if (!directory.exists()) {
            System.out.println("目录不存在 " + directory);
            directory.mkdirs();

            return new ArrayList<>();
        }
        if (!directory.isDirectory()) {
            System.out.println("不是目录: " + directory);
            return new ArrayList<>();
        }

        return Arrays.stream(Objects.requireNonNull(directory.listFiles()))
                .map(file -> {
                    configureLoader.setConfigClass((Class<T>) configClass);
                    return configureLoader.loadFromFile(file);
                })
                .toList();
    }

//    public List<?> LoadJsonDirectoryCreates(){
//        try {
//            File modulesDir = plugin.getDataFolder();
//
//            File[] moduleFolders = modulesDir.listFiles(File::isDirectory);
//            if (moduleFolders == null) {
//                return new ArrayList<>();
//            }
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//        return null
//    }
}
