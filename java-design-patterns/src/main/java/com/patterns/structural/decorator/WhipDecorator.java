package com.patterns.structural.decorator;

/**
 * 装饰者模式 - 具体装饰者：奶泡
 *
 * <p>在被装饰咖啡的基础上添加奶泡，增加描述和价格。
 * 多个装饰者可以叠加使用（例如：先加牛奶，再加奶泡）。
 */
public class WhipDecorator extends CoffeeDecorator {

    public WhipDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " + 奶泡";
    }

    @Override
    public double getCost() {
        return super.getCost() + 5.0; // 奶泡加价 5 元
    }
}
