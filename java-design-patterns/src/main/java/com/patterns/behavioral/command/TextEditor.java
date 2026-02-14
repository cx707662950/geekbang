package com.patterns.behavioral.command;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * 命令模式 - 调用者（Invoker）
 *
 * <p>调用者持有命令对象，负责执行命令并维护命令历史（支持撤销/重做）。
 * 调用者不知道具体命令的实现，只通过 Command 接口调用。
 *
 * <p>使用栈（Deque）维护命令历史：
 * <ul>
 *   <li>执行栈（commandHistory）：存储已执行的命令，用于撤销</li>
 *   <li>重做栈（redoStack）：存储被撤销的命令，用于重做</li>
 * </ul>
 */
public class TextEditor {

    /**
     * 已执行的命令历史栈（后进先出）。
     * 撤销时弹出栈顶命令并调用 undo()。
     */
    private final Deque<Command> commandHistory = new ArrayDeque<>();

    /**
     * 被撤销的命令栈（用于重做）。
     * 重做时弹出栈顶命令并重新执行。
     */
    private final Deque<Command> redoStack = new ArrayDeque<>();

    /**
     * 执行命令并将其加入历史记录。
     *
     * <p>执行新命令时清空重做栈（符合大多数编辑器的行为：
     * 新操作后，之前的重做历史失效）。
     *
     * @param command 要执行的命令
     */
    public void executeCommand(Command command) {
        System.out.println("\n[TextEditor] 执行命令: " + command.getDescription());
        command.execute();
        commandHistory.push(command); // 压入执行栈
        redoStack.clear();            // 清空重做栈
    }

    /**
     * 撤销最近执行的命令（Ctrl+Z）。
     *
     * <p>从历史栈弹出最近的命令，调用其 undo() 方法，
     * 并将其压入重做栈。
     */
    public void undo() {
        if (commandHistory.isEmpty()) {
            System.out.println("\n[TextEditor] 没有可撤销的操作");
            return;
        }
        Command command = commandHistory.pop(); // 弹出最近命令
        System.out.println("\n[TextEditor] 撤销: " + command.getDescription());
        command.undo();
        redoStack.push(command); // 压入重做栈
    }

    /**
     * 重做最近撤销的命令（Ctrl+Y）。
     *
     * <p>从重做栈弹出命令，重新执行，并压回历史栈。
     */
    public void redo() {
        if (redoStack.isEmpty()) {
            System.out.println("\n[TextEditor] 没有可重做的操作");
            return;
        }
        Command command = redoStack.pop(); // 弹出重做命令
        System.out.println("\n[TextEditor] 重做: " + command.getDescription());
        command.execute();
        commandHistory.push(command); // 压回历史栈
    }

    /**
     * 打印当前命令历史（用于调试）。
     */
    public void printHistory() {
        System.out.println("\n[TextEditor] 命令历史（最新在前）:");
        if (commandHistory.isEmpty()) {
            System.out.println("  （空）");
        }
        commandHistory.forEach(cmd -> System.out.println("  - " + cmd.getDescription()));
    }
}
