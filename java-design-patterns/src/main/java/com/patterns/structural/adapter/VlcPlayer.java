package com.patterns.structural.adapter;

/**
 * 适配器模式 - 具体被适配者：VLC 播放器
 *
 * <p>这是一个已存在的 VLC 播放器实现，它只能播放 VLC 格式。
 * 其接口与我们期望的 {@link MediaPlayer} 接口不兼容。
 */
public class VlcPlayer implements AdvancedMediaPlayer {

    @Override
    public void playVlc(String fileName) {
        System.out.println("[VlcPlayer] 正在播放 VLC 文件: " + fileName);
    }

    @Override
    public void playMp4(String fileName) {
        // VLC 播放器不支持 MP4，这里什么都不做
        System.out.println("[VlcPlayer] 不支持 MP4 格式");
    }
}
