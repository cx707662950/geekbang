package com.patterns.creational.factory;

/**
 * 工厂方法模式 - 具体产品：猫
 *
 * <p>实现 {@link Animal} 接口，表示猫这种具体动物。
 */
public class Cat implements Animal {

    private final String name;

    public Cat(String name) {
        this.name = name;
    }

    @Override
    public String speak() {
        return name + " 说: 喵喵！";
    }

    @Override
    public String getName() {
        return name;
    }
}
