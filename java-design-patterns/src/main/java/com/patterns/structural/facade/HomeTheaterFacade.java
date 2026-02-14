package com.patterns.structural.facade;

/**
 * 外观模式（Facade Pattern）- 外观类
 *
 * <p>意图：为子系统中的一组接口提供一个一致的界面，使子系统更容易使用。
 *
 * <p>现实类比：
 * 家庭影院系统有多个独立设备（投影仪、音响、DVD 播放器、灯光等），
 * 每次看电影需要逐一操控这些设备。外观模式提供一个简单的"看电影"按钮，
 * 背后自动协调所有设备的操作。
 *
 * <p>适用场景：
 * <ul>
 *   <li>为复杂子系统提供简单接口</li>
 *   <li>需要对客户端屏蔽子系统的复杂性</li>
 *   <li>分层架构中，外观作为每一层的入口（如 Service 层封装 DAO 层）</li>
 * </ul>
 *
 * <p>与适配器的区别：
 * <ul>
 *   <li>适配器：改变接口，使不兼容的接口协同工作</li>
 *   <li>外观：简化接口，隐藏复杂度，不改变原有接口</li>
 * </ul>
 */
public class HomeTheaterFacade {

    // 子系统组件（外观持有所有子系统的引用）
    private final Projector projector;
    private final SoundSystem soundSystem;
    private final DvdPlayer dvdPlayer;
    private final Lights lights;

    /**
     * 构造函数：初始化所有子系统组件。
     *
     * @param projector   投影仪
     * @param soundSystem 音响系统
     * @param dvdPlayer   DVD 播放器
     * @param lights      灯光系统
     */
    public HomeTheaterFacade(Projector projector, SoundSystem soundSystem,
                              DvdPlayer dvdPlayer, Lights lights) {
        this.projector = projector;
        this.soundSystem = soundSystem;
        this.dvdPlayer = dvdPlayer;
        this.lights = lights;
    }

    /**
     * 看电影（简化的外观方法）。
     *
     * <p>客户端只需调用此一个方法，外观类会协调所有子系统完成一系列操作：
     * 调暗灯光 → 开启投影仪 → 设置音响 → 播放 DVD
     *
     * @param movie 要播放的电影名称
     */
    public void watchMovie(String movie) {
        System.out.println("\n===== 准备观看电影: " + movie + " =====");
        lights.dim(10);                    // 调暗灯光至 10%
        projector.on();                    // 开启投影仪
        projector.setInput("DVD");         // 投影仪切换到 DVD 输入
        soundSystem.on();                  // 开启音响
        soundSystem.setVolume(60);         // 音量设置为 60
        dvdPlayer.on();                    // 开启 DVD 播放器
        dvdPlayer.play(movie);             // 开始播放
        System.out.println("===== 电影开始！享受观影！=====\n");
    }

    /**
     * 结束观影（关闭所有设备）。
     *
     * <p>客户端只需调用此方法，外观类会依次关闭所有子系统。
     */
    public void endMovie() {
        System.out.println("\n===== 电影结束，关闭所有设备 =====");
        dvdPlayer.stop();                  // 停止 DVD
        dvdPlayer.off();                   // 关闭 DVD 播放器
        soundSystem.off();                 // 关闭音响
        projector.off();                   // 关闭投影仪
        lights.on();                       // 恢复灯光
        System.out.println("===== 所有设备已关闭 =====\n");
    }
}
