package com.patterns.structural.adapter;

/**
 * 适配器模式（Adapter Pattern）- 目标接口
 *
 * <p>意图：将一个类的接口转换成客户希望的另一个接口。
 * 适配器使原本因接口不兼容而不能一起工作的类可以协同工作。
 *
 * <p>现实类比：
 * 就像电源适配器（充电头）可以将 220V 电压转换为手机需要的 5V 电压，
 * 适配器模式在不修改原有类的情况下实现接口转换。
 *
 * <p>适用场景：
 * <ul>
 *   <li>想使用一个已存在的类，但其接口不符合需求</li>
 *   <li>想创建一个可复用的类，与不相关的类协同工作</li>
 *   <li>需要使用第三方库，但其接口与现有代码不兼容</li>
 * </ul>
 *
 * <p>两种实现方式：
 * <ul>
 *   <li>类适配器：通过继承（Java 单继承限制，较少使用）</li>
 *   <li>对象适配器：通过组合（推荐，更灵活）</li>
 * </ul>
 */
public interface MediaPlayer {

    /**
     * 播放媒体文件。
     *
     * @param fileName 文件名（含扩展名）
     */
    void play(String fileName);
}
