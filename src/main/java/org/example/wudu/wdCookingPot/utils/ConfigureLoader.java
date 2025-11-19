package org.example.wudu.wdCookingPot.utils;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.serializer.SerializerFeature;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;

/**
 * 配置加载器类，用于从JSON字符串或文件加载配置，并将配置保存到文件
 * @param <T> 配置对象的类型
 */
@Data
public class ConfigureLoader<T> {
    // 配置对象的类型Class对象
    private Class<T> configClass;

    // 配置对象实例
    private T config;

    public ConfigureLoader() {
    }

    /**
     * 从JSON字符串加载配置
     * @param jsonString JSON字符串
     * @return 配置对象
     */
    public T loadFromString(String jsonString) {
        // 使用FastJSON将JSON字符串解析为配置对象
        this.config = JSON.parseObject(jsonString, configClass);
        return config;
    }

    /**
     * 从Json文件中载配置
     * @param jsonFile json文件
     * @return 配置对象
     */
    public T loadFromFile(File jsonFile) {
        String json = null;  // 用于存储从文件读取的JSON字符串
        try {
            // 读取文件所有行并合并为一个字符串
            json = Files.readString(jsonFile.toPath());  // 将文件内容读取为字符串

        } catch (IOException e) {
            throw new RuntimeException("未能将配置从文件中读取: " + jsonFile, e);
        }

        return this.loadFromString(json);  // 调用loadFromString方法处理JSON字符串并返回配置对象
    }

    /**
     * 保存配置到文件
     * @param jsonFile 目标文件
     */
    public void saveToFile(File jsonFile) {
        // 检查配置是否存在
        if (config == null) {
            throw new RuntimeException("没有配置可保存");
        }

        try(FileWriter fileWriter = new FileWriter(jsonFile)) {

            // 将配置对象转换为格式化的JSON字符串
            String jsonContent = JSON.toJSONString(config, SerializerFeature.PrettyFormat);

            // 将JSON内容写入文件
            fileWriter.write(jsonContent);
        } catch (IOException e) {
            throw new RuntimeException("未能将配置保存到文件中: " + jsonFile, e);
        }
    }
}

