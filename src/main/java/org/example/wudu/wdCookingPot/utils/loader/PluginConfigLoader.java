package org.example.wudu.wdCookingPot.utils.loader;

import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/**
 * 泛型类PluginConfigLoader，用于加载插件配置文件
 * @param <T> 配置对象的类型
 */
public class PluginConfigLoader<T>{
    // 定义包名的常量
    private static final String PACKAGE = "org.example.wudu.wdCookingPot";
    // JavaPlugin实例，用于访问插件相关功能
    private final JavaPlugin plugin;
    // 配置加载器实例，用于实际加载配置文件
    private final ConfigureLoader<T> configureLoader;

    /**
     * 构造函数，初始化PluginConfigLoader
     * @param plugin JavaPlugin实例
     */
    public PluginConfigLoader(JavaPlugin plugin) {
        this.plugin = plugin;
        this.configureLoader = new ConfigureLoader<>();
    }

/**
 * 插件配置加载器构造函数
 * @param plugin Java插件实例，用于获取插件相关信息
 * @param configureLoader 配置加载器实例，用于加载配置文件
 */
    public PluginConfigLoader(JavaPlugin plugin, ConfigureLoader<T> configureLoader) {
    // 将传入的插件实例保存到类成员变量中
        this.plugin = plugin;
    // 将传入的配置加载器保存到类成员变量中
        this.configureLoader = configureLoader;
    }

    /**
     * 从插件数据文件夹中的指定目录加载JSON配置文件
     * @param directoryName 目录名称
     * @param configClass 配置对象的类对象
     * @return 配置对象列表
     */
    public List<T> pluginLoadJsonDirectoryCreates(String directoryName,Class<T> configClass){
        // 获取插件数据文件夹中的指定目录文件
        File pluginFile = new File(plugin.getDataFolder(),directoryName);

        // 记录目录中的文件列表信息
        plugin.getLogger().info(Arrays.toString(pluginFile.listFiles()));

        // 调用实际加载方法
        return loadJsonDirectoryCreates(pluginFile, configClass);
    }

    /**
     * 从指定目录加载JSON配置文件
     * @param directory 目录文件
     * @param configClass 配置对象的类对象
     * @return 配置对象列表
     */
    public List<T> loadJsonDirectoryCreates(File directory,Class<T> configClass){
        // 检查目录是否存在
        if (!directory.exists()) {
            System.out.println("目录不存在 " + directory);
            // 如果不存在则创建目录
            directory.mkdirs();

            return new ArrayList<>();
        }
        // 检查是否为目录
        if (!directory.isDirectory()) {
            System.out.println("不是目录: " + directory);
            return new ArrayList<>();
        }

        // 处理目录中的所有JSON文件
        return Arrays.stream(Objects.requireNonNull(directory.listFiles()))
                // 过滤出JSON文件
                .filter(jsonFile -> jsonFile.getName().toLowerCase().endsWith(".json"))
                // 映射为配置对象
                .map(file -> {
                    configureLoader.setConfigClass(configClass);
                    return configureLoader.loadFromFile(file);
                })
                // 收集为列表
                .toList();
    }

    /**
     * 注释掉的旧方法，用于从JSON目录加载配置
     * 该方法似乎未完成且存在语法错误
    */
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
//        return null;
//    }
}
