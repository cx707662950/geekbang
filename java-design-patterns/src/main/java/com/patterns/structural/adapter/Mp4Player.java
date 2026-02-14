package com.patterns.structural.adapter;

/**
 * 适配器模式 - 具体被适配者：MP4 播放器
 *
 * <p>这是一个已存在的 MP4 播放器实现，它只能播放 MP4 格式。
 */
public class Mp4Player implements AdvancedMediaPlayer {

    @Override
    public void playVlc(String fileName) {
        // MP4 播放器不支持 VLC，这里什么都不做
        System.out.println("[Mp4Player] 不支持 VLC 格式");
    }

    @Override
    public void playMp4(String fileName) {
        System.out.println("[Mp4Player] 正在播放 MP4 文件: " + fileName);
    }
}
