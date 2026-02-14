package com.patterns.structural.decorator;

/**
 * 装饰者模式 - 具体装饰者：牛奶
 *
 * <p>在被装饰咖啡的基础上添加牛奶，增加描述和价格。
 * 具体装饰者只需关注"增量"部分，通过 super 调用委托原有逻辑。
 */
public class MilkDecorator extends CoffeeDecorator {

    public MilkDecorator(Coffee coffee) {
        super(coffee);
    }

    /**
     * 在原描述基础上追加 "+ 牛奶"。
     */
    @Override
    public String getDescription() {
        // 调用父类（委托给被装饰对象），再追加自己的部分
        return super.getDescription() + " + 牛奶";
    }

    /**
     * 在原价格基础上增加牛奶费用（3 元）。
     */
    @Override
    public double getCost() {
        return super.getCost() + 3.0; // 牛奶加价 3 元
    }
}
