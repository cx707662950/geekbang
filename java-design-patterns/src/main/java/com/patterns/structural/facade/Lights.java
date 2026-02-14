package com.patterns.structural.facade;

/** 外观模式 - 子系统：灯光控制 */
public class Lights {

    public void on() {
        System.out.println("  [灯光] 灯光已全亮");
    }

    public void dim(int level) {
        System.out.println("  [灯光] 灯光亮度调至: " + level + "%");
    }
}
