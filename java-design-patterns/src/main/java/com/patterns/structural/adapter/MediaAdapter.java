package com.patterns.structural.adapter;

/**
 * 适配器模式 - 适配器（对象适配器实现）
 *
 * <p>MediaAdapter 实现了 {@link MediaPlayer} 接口（目标接口），
 * 内部持有 {@link AdvancedMediaPlayer} 的引用（被适配者），
 * 通过组合方式将 AdvancedMediaPlayer 的接口转换为 MediaPlayer 接口。
 *
 * <p>工作原理：
 * <pre>
 * 客户端 ---调用 play()--> MediaAdapter ---委托---> VlcPlayer/Mp4Player
 * (使用 MediaPlayer 接口)               (内部转换)  (被适配者)
 * </pre>
 */
public class MediaAdapter implements MediaPlayer {

    /**
     * 持有被适配者的引用（组合关系）。
     * 根据文件格式选择合适的高级播放器。
     */
    private final AdvancedMediaPlayer advancedMediaPlayer;

    /**
     * 构造函数：根据音频格式选择对应的高级播放器。
     *
     * @param audioType 音频类型，如 "vlc" 或 "mp4"
     * @throws IllegalArgumentException 当传入不支持的类型时抛出
     */
    public MediaAdapter(String audioType) {
        switch (audioType.toLowerCase()) {
            case "vlc":
                // 创建 VLC 播放器作为被适配者
                this.advancedMediaPlayer = new VlcPlayer();
                break;
            case "mp4":
                // 创建 MP4 播放器作为被适配者
                this.advancedMediaPlayer = new Mp4Player();
                break;
            default:
                throw new IllegalArgumentException("不支持的格式: " + audioType);
        }
    }

    /**
     * 实现目标接口的 play 方法，内部委托给对应的高级播放器。
     *
     * <p>适配器的核心逻辑：将 play(fileName) 的调用
     * 转换为 playVlc(fileName) 或 playMp4(fileName)。
     *
     * @param fileName 文件名
     */
    @Override
    public void play(String fileName) {
        // 通过文件扩展名判断格式，委托给对应的高级播放器
        if (fileName.endsWith(".vlc")) {
            advancedMediaPlayer.playVlc(fileName);
        } else if (fileName.endsWith(".mp4")) {
            advancedMediaPlayer.playMp4(fileName);
        } else {
            System.out.println("[MediaAdapter] 不支持的文件格式: " + fileName);
        }
    }
}
