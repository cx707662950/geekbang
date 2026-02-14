package com.patterns.creational.prototype;

/**
 * 原型模式 - 具体原型：矩形
 */
public class Rectangle extends Shape {

    /** 矩形宽度 */
    private double width;

    /** 矩形高度 */
    private double height;

    public Rectangle(String color, double width, double height) {
        this.color = color;
        this.width = width;
        this.height = height;
        this.type = "矩形";
    }

    @Override
    public double area() {
        // 矩形面积公式: 宽 * 高
        return width * height;
    }

    public double getWidth() { return width; }
    public void setWidth(double width) { this.width = width; }

    public double getHeight() { return height; }
    public void setHeight(double height) { this.height = height; }
}
