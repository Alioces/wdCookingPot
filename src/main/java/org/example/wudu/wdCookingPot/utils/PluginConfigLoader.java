package org.example.wudu.wdCookingPot.utils;

import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class PluginConfigLoader<T>{
    private static final String PACKAGE = "org.example.wudu.wdCookingPot";
    private final JavaPlugin plugin;
    private final ConfigureLoader<T> configureLoader = new ConfigureLoader<>();


    public PluginConfigLoader(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    public List<T> pluginLoadJsonDirectoryCreates(String directoryName,Class<T> configClass){
        File pluginFile = new File(plugin.getDataFolder(),directoryName);

        plugin.getLogger().info(Arrays.toString(pluginFile.listFiles()));

        return loadJsonDirectoryCreates(pluginFile,configClass);
    }

    public List<T> loadJsonDirectoryCreates(File directory,Class<T> configClass){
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
                .filter(jsonFile -> jsonFile.getName().toLowerCase().endsWith(".json"))
                .map(file -> {
                    configureLoader.setConfigClass(configClass);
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
