package com.patterns.structural.facade;

/** 外观模式 - 子系统：音响系统 */
public class SoundSystem {

    public void on() {
        System.out.println("  [音响] 已开启");
    }

    public void off() {
        System.out.println("  [音响] 已关闭");
    }

    public void setVolume(int volume) {
        System.out.println("  [音响] 音量设置为: " + volume);
    }
}
