package com.patterns.creational.prototype;

/**
 * 原型模式（Prototype Pattern）- 抽象原型
 *
 * <p>意图：用原型实例指定创建对象的种类，通过拷贝这些原型来创建新的对象。
 *
 * <p>适用场景：
 * <ul>
 *   <li>对象的创建成本较高（如需要大量计算或 IO 操作），通过克隆更高效</li>
 *   <li>需要创建大量相似对象时</li>
 *   <li>对象的类在运行时才能确定</li>
 * </ul>
 *
 * <p>Java 中的实现：
 * Java 提供了 {@link Cloneable} 接口和 {@link Object#clone()} 方法支持原型模式。
 * 需要注意深拷贝（Deep Copy）与浅拷贝（Shallow Copy）的区别：
 * <ul>
 *   <li>浅拷贝：只拷贝基本类型和引用，引用类型共享同一对象</li>
 *   <li>深拷贝：递归拷贝所有引用类型，完全独立的副本</li>
 * </ul>
 */
public abstract class Shape implements Cloneable {

    /** 图形颜色 */
    protected String color;

    /** 图形类型标识 */
    protected String type;

    /**
     * 计算图形面积（由子类实现具体逻辑）。
     *
     * @return 图形面积
     */
    public abstract double area();

    /**
     * 克隆当前图形（原型模式核心方法）。
     *
     * <p>此处使用 Object.clone() 实现浅拷贝。
     * 对于只包含基本类型和不可变对象（如 String）的类，浅拷贝即等同于深拷贝。
     *
     * @return 当前图形的一个副本
     */
    @Override
    public Shape clone() {
        try {
            // Object.clone() 创建对象的浅拷贝
            return (Shape) super.clone();
        } catch (CloneNotSupportedException e) {
            // 由于实现了 Cloneable，此异常理论上不会抛出
            throw new RuntimeException("克隆失败: " + e.getMessage(), e);
        }
    }

    // ==================== Getter / Setter ====================

    public String getColor() { return color; }

    public void setColor(String color) { this.color = color; }

    public String getType() { return type; }

    @Override
    public String toString() {
        return type + "{color='" + color + "', area=" + String.format("%.2f", area()) + "}";
    }
}
