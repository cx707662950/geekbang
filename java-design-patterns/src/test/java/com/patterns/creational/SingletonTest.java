package com.patterns.creational;

import com.patterns.creational.singleton.DatabaseConnection;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * 单例模式单元测试
 */
class SingletonTest {

    /**
     * 验证多次调用 getInstance() 返回同一个实例。
     */
    @Test
    void shouldReturnSameInstance() {
        DatabaseConnection conn1 = DatabaseConnection.getInstance();
        DatabaseConnection conn2 = DatabaseConnection.getInstance();

        // 使用 assertSame 验证是同一个对象（而非相等的对象）
        assertSame(conn1, conn2, "单例模式应该返回同一个实例");
    }

    /**
     * 验证实例不为 null。
     */
    @Test
    void instanceShouldNotBeNull() {
        assertNotNull(DatabaseConnection.getInstance());
    }

    /**
     * 验证查询方法正常工作。
     */
    @Test
    void shouldExecuteQuery() {
        DatabaseConnection conn = DatabaseConnection.getInstance();
        String result = conn.query("SELECT 1");
        assertNotNull(result);
        assertTrue(result.contains("SELECT 1"));
    }
}
