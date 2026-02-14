package com.patterns.structural.facade;

/** 外观模式 - 子系统：DVD 播放器 */
public class DvdPlayer {

    public void on() {
        System.out.println("  [DVD播放器] 已开启");
    }

    public void off() {
        System.out.println("  [DVD播放器] 已关闭");
    }

    public void play(String movie) {
        System.out.println("  [DVD播放器] 正在播放: " + movie);
    }

    public void stop() {
        System.out.println("  [DVD播放器] 已停止播放");
    }
}
