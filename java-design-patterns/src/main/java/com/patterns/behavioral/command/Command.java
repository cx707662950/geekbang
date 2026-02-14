package com.patterns.behavioral.command;

/**
 * 命令模式（Command Pattern）- 命令接口
 *
 * <p>意图：将请求封装为一个对象，从而可以：
 * <ul>
 *   <li>用不同的请求参数化客户端</li>
 *   <li>对请求排队或记录日志</li>
 *   <li>支持可撤销的操作（Undo/Redo）</li>
 * </ul>
 *
 * <p>适用场景：
 * <ul>
 *   <li>需要将操作参数化（回调函数的面向对象替代）</li>
 *   <li>需要支持撤销/重做（如文本编辑器、IDE）</li>
 *   <li>需要实现事务（将多个命令打包，原子执行或回滚）</li>
 *   <li>任务队列、消息队列（生产者-消费者）</li>
 * </ul>
 *
 * <p>组成角色：
 * <ul>
 *   <li>Command（命令接口）：本接口</li>
 *   <li>ConcreteCommand（具体命令）：封装接收者和动作</li>
 *   <li>Invoker（调用者）：持有并执行命令（如 TextEditor）</li>
 *   <li>Receiver（接收者）：真正执行操作的对象（如 Document）</li>
 * </ul>
 */
public interface Command {

    /**
     * 执行命令。
     */
    void execute();

    /**
     * 撤销命令（将操作还原）。
     */
    void undo();

    /**
     * 获取命令描述（用于历史记录显示）。
     *
     * @return 命令描述
     */
    String getDescription();
}
