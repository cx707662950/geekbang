package com.patterns.behavioral.command;

/**
 * 命令模式 - 具体命令：插入文本
 *
 * <p>封装"插入文本"操作，包含执行和撤销逻辑。
 * 撤销插入操作 = 删除刚刚插入的文本。
 */
public class InsertTextCommand implements Command {

    /** 接收者：真正执行操作的文档对象 */
    private final Document document;

    /** 要插入的文本（执行时使用，撤销时用于计算删除长度） */
    private final String text;

    /**
     * @param document 目标文档
     * @param text     要插入的文本
     */
    public InsertTextCommand(Document document, String text) {
        this.document = document;
        this.text = text;
    }

    /**
     * 执行：调用接收者的插入方法。
     */
    @Override
    public void execute() {
        document.insert(text);
    }

    /**
     * 撤销：删除已插入的文本（逆操作）。
     */
    @Override
    public void undo() {
        System.out.println("[InsertTextCommand] 撤销插入操作");
        document.delete(text.length());
    }

    @Override
    public String getDescription() {
        return "插入文本: \"" + text + "\"";
    }
}
