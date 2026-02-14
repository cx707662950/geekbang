package com.patterns.structural.facade;

/** 外观模式 - 子系统：投影仪 */
public class Projector {

    public void on() {
        System.out.println("  [投影仪] 已开启");
    }

    public void off() {
        System.out.println("  [投影仪] 已关闭");
    }

    public void setInput(String input) {
        System.out.println("  [投影仪] 输入源切换为: " + input);
    }
}
