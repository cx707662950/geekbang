package com.patterns.structural.decorator;

/**
 * 装饰者模式 - 具体装饰者：糖
 *
 * <p>在被装饰咖啡的基础上添加糖，增加描述和价格。
 */
public class SugarDecorator extends CoffeeDecorator {

    public SugarDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " + 糖";
    }

    @Override
    public double getCost() {
        return super.getCost() + 1.5; // 糖加价 1.5 元
    }
}
