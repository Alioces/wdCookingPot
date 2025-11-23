package org.example.wudu.wdCookingPot.item.recipe.product;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Random;

/**
 * Probability类用于表示概率范围，并提供判断随机数是否在该范围内的方法
 * 使用@Data和@AllArgsConstructor注解，自动生成getter/setter和全参数构造方法
 */
@Data
@AllArgsConstructor
public class Probability {

    // 最大概率限制值
    private double maxLimit;
    // 最小概率限制值
    private double minLimit;

    /**
     * 默认构造方法，初始化概率范围为[0.0, 100.0]
     */
    public Probability() {
        this.maxLimit = 100.0;
        this.minLimit = 0.0;
    }

/**
 * 判断随机数是否在指定范围内
 * @param random 随机数生成器对象
 * @return 如果随机数在[minLimit, maxLimit]范围内返回true，否则返回false
 */
    public boolean isSucceed(Random random){
    // 生成一个0到100之间的随机小数
        double temp = random.nextDouble(0,100);
    // 判断随机数是否在[minLimit, maxLimit]范围内，并返回结果
        return minLimit <= temp && temp <= maxLimit;
    };

/**
 * 根据给定的种子值判断是否成功
 * @param send 用于初始化随机数生成器的种子值
 * @return 返回一个布尔值表示是否成功
 */
    public boolean isSucceed(long send){
    // 使用给定的种子值创建一个随机数生成器
        Random random = new Random(send);
    // 调用重载的isSucceed方法，传入随机数生成器
        return this.isSucceed(random);
    }
/**
 * 判断操作是否成功的方法
 * 该方法使用随机数生成器来模拟操作的成功与否
 * @return 返回一个布尔值，表示操作是否成功
 */
    public boolean isSucceed(){
    // 创建一个Random对象，用于生成随机数
        Random random = new Random();
    // 调用重载的isSucceed方法，并传入随机数生成器作为参数
        return this.isSucceed(random);
    }
}
