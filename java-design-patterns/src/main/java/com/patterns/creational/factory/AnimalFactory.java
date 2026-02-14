package com.patterns.creational.factory;

/**
 * 工厂方法模式 - 工厂类（简单工厂变体）
 *
 * <p>通过静态方法根据类型创建不同的动物对象，将对象的创建逻辑集中管理。
 *
 * <p>与标准工厂方法模式的区别：
 * <ul>
 *   <li>简单工厂：一个工厂类创建所有产品，使用条件分支</li>
 *   <li>工厂方法：每个产品对应一个工厂子类，通过多态实现扩展</li>
 * </ul>
 *
 * <p>扩展方式：若需要新增动物类型（如 Bird），只需：
 * <ol>
 *   <li>新建 Bird 类实现 Animal 接口</li>
 *   <li>在 createAnimal 方法中新增 "bird" 分支</li>
 * </ol>
 */
public class AnimalFactory {

    /**
     * 根据类型名称创建对应的动物实例。
     *
     * @param type 动物类型，支持 "dog"（狗）和 "cat"（猫），不区分大小写
     * @param name 动物名称
     * @return 对应类型的 Animal 实例
     * @throws IllegalArgumentException 当传入不支持的动物类型时抛出
     */
    public static Animal createAnimal(String type, String name) {
        if (type == null || type.isEmpty()) {
            throw new IllegalArgumentException("动物类型不能为空");
        }

        switch (type.toLowerCase()) {
            case "dog":
                return new Dog(name);
            case "cat":
                return new Cat(name);
            default:
                throw new IllegalArgumentException("不支持的动物类型: " + type
                        + "，支持类型: dog, cat");
        }
    }
}
