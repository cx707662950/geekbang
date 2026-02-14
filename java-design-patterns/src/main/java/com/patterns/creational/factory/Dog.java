package com.patterns.creational.factory;

/**
 * 工厂方法模式 - 具体产品：狗
 *
 * <p>实现 {@link Animal} 接口，表示狗这种具体动物。
 */
public class Dog implements Animal {

    private final String name;

    public Dog(String name) {
        this.name = name;
    }

    @Override
    public String speak() {
        return name + " 说: 汪汪！";
    }

    @Override
    public String getName() {
        return name;
    }
}
