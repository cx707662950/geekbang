package com.patterns.structural.decorator;

/**
 * 装饰者模式 - 具体组件：浓缩咖啡（被装饰的基础对象）
 *
 * <p>这是最基础的咖啡类型，装饰者会在此基础上添加额外功能。
 */
public class Espresso implements Coffee {

    @Override
    public String getDescription() {
        return "浓缩咖啡(Espresso)";
    }

    @Override
    public double getCost() {
        return 15.0; // 基础价格 15 元
    }
}
