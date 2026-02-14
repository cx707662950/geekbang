package com.patterns.behavioral.command;

/**
 * 命令模式 - 接收者（Receiver）
 *
 * <p>接收者知道如何执行实际操作，具体命令会调用接收者的方法。
 * 接收者和命令分离，接收者不需要了解命令模式的存在。
 */
public class Document {

    /** 文档内容（使用 StringBuilder 支持高效字符串操作） */
    private StringBuilder content;

    public Document() {
        this.content = new StringBuilder();
    }

    /**
     * 在文档末尾插入文本。
     *
     * @param text 要插入的文本
     */
    public void insert(String text) {
        content.append(text);
        System.out.println("[Document] 插入文本: \"" + text + "\"");
        System.out.println("[Document] 当前内容: \"" + content + "\"");
    }

    /**
     * 从文档末尾删除指定长度的文本。
     *
     * @param length 要删除的字符数
     */
    public void delete(int length) {
        if (length > content.length()) {
            length = content.length();
        }
        String deleted = content.substring(content.length() - length);
        content.delete(content.length() - length, content.length());
        System.out.println("[Document] 删除文本: \"" + deleted + "\"");
        System.out.println("[Document] 当前内容: \"" + content + "\"");
    }

    /**
     * 获取当前文档内容。
     *
     * @return 文档内容字符串
     */
    public String getContent() {
        return content.toString();
    }
}
