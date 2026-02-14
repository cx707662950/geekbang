package com.patterns.behavioral.observer;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 观察者模式 - 主题（Subject/Publisher）
 *
 * <p>维护观察者列表，在状态变化时通知所有已注册的观察者。
 * 这里实现为一个通用的事件频道，支持按事件类型分发。
 *
 * <p>本示例模拟一个新闻发布系统：
 * <ul>
 *   <li>发布者（主题）：NewsChannel（新闻频道）</li>
 *   <li>订阅者（观察者）：各种读者/用户</li>
 * </ul>
 *
 * @param <T> 事件数据的类型
 */
public class EventChannel<T> {

    /**
     * 观察者注册表，按事件类型分组存储。
     * Key：事件类型（如 "breaking_news", "sports"）
     * Value：该事件类型的观察者列表
     */
    private final Map<String, List<Observer<T>>> observers = new HashMap<>();

    /** 频道名称 */
    private final String channelName;

    public EventChannel(String channelName) {
        this.channelName = channelName;
    }

    /**
     * 注册观察者（订阅特定事件类型）。
     *
     * @param eventType 要订阅的事件类型
     * @param observer  观察者
     */
    public void subscribe(String eventType, Observer<T> observer) {
        // computeIfAbsent：如果 key 不存在，则创建新列表
        observers.computeIfAbsent(eventType, k -> new ArrayList<>()).add(observer);
        System.out.println("[" + channelName + "] 新订阅者注册，事件类型: " + eventType);
    }

    /**
     * 移除观察者（取消订阅）。
     *
     * @param eventType 事件类型
     * @param observer  要移除的观察者
     */
    public void unsubscribe(String eventType, Observer<T> observer) {
        List<Observer<T>> eventObservers = observers.get(eventType);
        if (eventObservers != null) {
            eventObservers.remove(observer);
            System.out.println("[" + channelName + "] 取消订阅，事件类型: " + eventType);
        }
    }

    /**
     * 发布事件，通知所有订阅了该事件类型的观察者。
     *
     * <p>遍历观察者列表，逐一调用 update 方法。
     * 观察者之间相互独立，一个观察者的异常不影响其他观察者。
     *
     * @param eventType 事件类型
     * @param data      事件数据
     */
    public void publish(String eventType, T data) {
        System.out.println("\n[" + channelName + "] 发布事件: " + eventType);
        List<Observer<T>> eventObservers = observers.getOrDefault(eventType, new ArrayList<>());

        if (eventObservers.isEmpty()) {
            System.out.println("[" + channelName + "] 暂无订阅者");
            return;
        }

        // 通知所有观察者
        for (Observer<T> observer : eventObservers) {
            try {
                observer.update(eventType, data);
            } catch (Exception e) {
                // 隔离观察者异常，不影响其他观察者
                System.err.println("[" + channelName + "] 观察者通知异常: " + e.getMessage());
            }
        }
    }
}
