package com.patterns.structural.decorator;

/**
 * 装饰者模式 - 抽象装饰者基类
 *
 * <p>关键设计点：
 * <ol>
 *   <li>实现了 {@link Coffee} 接口（与被装饰对象类型相同，保证透明性）</li>
 *   <li>内部持有一个 Coffee 引用（组合关系，可以装饰任何 Coffee 实现）</li>
 *   <li>方法调用默认委托给被装饰对象（子类通过 super 调用再追加行为）</li>
 * </ol>
 *
 * <p>装饰者的"透明性"：
 * 装饰者和被装饰者实现同一接口，客户端无需区分两者，可以统一处理。
 */
public abstract class CoffeeDecorator implements Coffee {

    /**
     * 被装饰的咖啡对象。
     * 使用 protected 允许子类直接访问，但外部无法访问（封装性）。
     */
    protected final Coffee decoratedCoffee;

    /**
     * 构造函数：接受被装饰的咖啡对象。
     *
     * @param coffee 要装饰的咖啡（可以是基础咖啡，也可以是已经被装饰过的咖啡）
     */
    public CoffeeDecorator(Coffee coffee) {
        this.decoratedCoffee = coffee;
    }

    /**
     * 默认实现：委托给被装饰对象。
     * 子类装饰者在此基础上追加描述。
     */
    @Override
    public String getDescription() {
        return decoratedCoffee.getDescription();
    }

    /**
     * 默认实现：委托给被装饰对象。
     * 子类装饰者在此基础上追加费用。
     */
    @Override
    public double getCost() {
        return decoratedCoffee.getCost();
    }
}
