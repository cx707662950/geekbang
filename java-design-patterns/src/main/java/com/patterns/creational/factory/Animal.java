package com.patterns.creational.factory;

/**
 * 工厂方法模式（Factory Method Pattern）- 产品接口
 *
 * <p>意图：定义一个创建对象的接口，让子类决定实例化哪个类。
 * 工厂方法使一个类的实例化延迟到其子类。
 *
 * <p>适用场景：
 * <ul>
 *   <li>不知道要创建的具体类</li>
 *   <li>希望子类来指定创建的对象</li>
 *   <li>将创建职责委托给多个辅助子类中的某一个</li>
 * </ul>
 */
public interface Animal {

    /**
     * 发出声音——每种动物的实现不同。
     *
     * @return 动物发出的声音描述
     */
    String speak();

    /**
     * 获取动物名称。
     *
     * @return 动物名称
     */
    String getName();
}
