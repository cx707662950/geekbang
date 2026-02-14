package com.patterns.structural.decorator;

/**
 * 装饰者模式（Decorator Pattern）- 组件接口
 *
 * <p>意图：动态地给对象添加额外的职责。就增加功能而言，装饰器模式相比生成子类更为灵活。
 *
 * <p>现实类比：
 * 咖啡订单系统——基础咖啡（Espresso）可以动态添加配料（牛奶、糖浆、奶泡），
 * 每种配料既增加描述又增加价格，而无需创建所有组合的子类。
 *
 * <p>适用场景：
 * <ul>
 *   <li>想在不影响其他对象的情况下，以动态、透明的方式给单个对象添加职责</li>
 *   <li>想增加功能，但通过子类扩展不切实际（子类数量会爆炸式增长）</li>
 *   <li>Java I/O 流就是装饰者模式的经典应用（BufferedReader 装饰 FileReader）</li>
 * </ul>
 *
 * <p>与继承的区别：
 * <ul>
 *   <li>继承：编译时静态确定，所有实例都有相同的增强行为</li>
 *   <li>装饰者：运行时动态确定，可以选择性地给特定对象添加行为</li>
 * </ul>
 */
public interface Coffee {

    /**
     * 获取咖啡描述。
     *
     * @return 咖啡及其配料的完整描述
     */
    String getDescription();

    /**
     * 获取咖啡价格（单位：元）。
     *
     * @return 咖啡总价格
     */
    double getCost();
}
