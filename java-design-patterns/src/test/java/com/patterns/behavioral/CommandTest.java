package com.patterns.behavioral;

import com.patterns.behavioral.command.Document;
import com.patterns.behavioral.command.InsertTextCommand;
import com.patterns.behavioral.command.TextEditor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * 命令模式单元测试
 */
class CommandTest {

    private Document document;
    private TextEditor editor;

    @BeforeEach
    void setUp() {
        document = new Document();
        editor = new TextEditor();
    }

    /**
     * 验证执行命令后内容正确。
     */
    @Test
    void executeCommandShouldInsertText() {
        editor.executeCommand(new InsertTextCommand(document, "Hello"));
        assertEquals("Hello", document.getContent());
    }

    /**
     * 验证撤销操作恢复之前状态。
     */
    @Test
    void undoShouldRevertToLastState() {
        editor.executeCommand(new InsertTextCommand(document, "Hello"));
        editor.executeCommand(new InsertTextCommand(document, " World"));

        assertEquals("Hello World", document.getContent());

        editor.undo(); // 撤销 " World"
        assertEquals("Hello", document.getContent());
    }

    /**
     * 验证重做操作重新应用被撤销的命令。
     */
    @Test
    void redoShouldReapplyUndoneCommand() {
        editor.executeCommand(new InsertTextCommand(document, "Hello"));
        editor.executeCommand(new InsertTextCommand(document, " World"));
        editor.undo();
        editor.redo();

        assertEquals("Hello World", document.getContent());
    }

    /**
     * 验证新命令执行后重做栈被清空。
     */
    @Test
    void newCommandShouldClearRedoStack() {
        editor.executeCommand(new InsertTextCommand(document, "Hello"));
        editor.undo();

        // 执行新命令（清空重做栈）
        editor.executeCommand(new InsertTextCommand(document, "New"));
        editor.redo(); // 重做栈为空，无效果

        assertEquals("New", document.getContent());
    }
}
