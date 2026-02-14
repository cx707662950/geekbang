package com.patterns.behavioral.observer;

/**
 * 观察者模式（Observer Pattern）- 观察者接口
 *
 * <p>意图：定义对象间的一种一对多的依赖关系，当一个对象的状态发生改变时，
 * 所有依赖于它的对象都得到通知并自动更新。
 *
 * <p>也称为：发布-订阅模式（Publish-Subscribe）、事件监听模式
 *
 * <p>适用场景：
 * <ul>
 *   <li>一个抽象模型有两方面，其中一方面依赖另一方面（MVC 中 View 依赖 Model）</li>
 *   <li>一个对象的改变需要同时改变其他对象，且不知道有多少对象需要改变</li>
 *   <li>事件驱动系统：GUI 事件、消息队列、WebSocket 推送</li>
 * </ul>
 *
 * <p>Java 内置支持：
 * <ul>
 *   <li>{@link java.util.Observer} 和 {@link java.util.Observable}（已废弃）</li>
 *   <li>各种 Listener 接口（ActionListener, EventListener 等）</li>
 *   <li>Spring 的 ApplicationEvent 机制</li>
 * </ul>
 *
 * @param <T> 通知数据的类型
 */
public interface Observer<T> {

    /**
     * 接收主题通知并更新自身状态。
     *
     * @param event 通知的事件类型描述
     * @param data  通知携带的数据
     */
    void update(String event, T data);
}
