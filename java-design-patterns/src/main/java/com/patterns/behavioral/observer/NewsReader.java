package com.patterns.behavioral.observer;

/**
 * 观察者模式 - 具体观察者：新闻读者
 *
 * <p>实现 {@link Observer} 接口，接收新闻频道推送的新闻通知。
 */
public class NewsReader implements Observer<String> {

    /** 读者名称 */
    private final String name;

    public NewsReader(String name) {
        this.name = name;
    }

    /**
     * 接收新闻通知并打印。
     *
     * @param event 事件类型（如 "breaking_news"）
     * @param data  新闻内容
     */
    @Override
    public void update(String event, String data) {
        System.out.println("  [读者:" + name + "] 收到 [" + event + "] 通知: " + data);
    }

    public String getName() {
        return name;
    }
}
