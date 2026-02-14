package com.patterns.structural.adapter;

/**
 * 适配器模式 - 被适配者接口（Adaptee Interface）
 *
 * <p>这是一个高级媒体播放器接口，支持 VLC 和 MP4 格式。
 * 它的接口与我们的目标接口 {@link MediaPlayer} 不同，需要通过适配器桥接。
 */
public interface AdvancedMediaPlayer {

    /**
     * 播放 VLC 格式文件。
     *
     * @param fileName VLC 文件名
     */
    void playVlc(String fileName);

    /**
     * 播放 MP4 格式文件。
     *
     * @param fileName MP4 文件名
     */
    void playMp4(String fileName);
}
