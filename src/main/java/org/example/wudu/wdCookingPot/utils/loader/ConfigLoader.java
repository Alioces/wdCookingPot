package org.example.wudu.wdCookingPot.utils.loader;

import com.alibaba.fastjson.parser.ParserConfig;

/**
 * 这是一个函数式接口，用于配置加载器
 * 函数式接口是指有且仅有一个抽象方法的接口
 * &#064;FunctionalInterface  注解确保接口中只有一个抽象方法
 */
@FunctionalInterface  // 表明这是一个函数式接口，有且仅有一个抽象方法
public interface ConfigLoader {  // 定义一个名为 ConfigLoader 的公共接口

    /**
     * 初始化加载器的抽象方法
     * 此方法没有参数和返回值
     * 实现此接口的类需要提供具体的初始化逻辑
     */
    void initLoader(ParserConfig config);  // 定义一个抽象方法 initLoader，用于初始化配置加载器
}
