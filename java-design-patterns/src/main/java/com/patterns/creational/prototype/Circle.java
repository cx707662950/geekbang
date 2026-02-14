package com.patterns.creational.prototype;

/**
 * 原型模式 - 具体原型：圆形
 */
public class Circle extends Shape {

    /** 圆形半径 */
    private double radius;

    public Circle(String color, double radius) {
        this.color = color;
        this.radius = radius;
        this.type = "圆形";
    }

    @Override
    public double area() {
        // 圆面积公式: π * r²
        return Math.PI * radius * radius;
    }

    public double getRadius() { return radius; }

    public void setRadius(double radius) { this.radius = radius; }
}
