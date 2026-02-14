package com.patterns.creational;

import com.patterns.creational.builder.Computer;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * 建造者模式单元测试
 */
class BuilderTest {

    /**
     * 验证必填字段正确设置。
     */
    @Test
    void shouldSetRequiredFields() {
        Computer computer = new Computer.Builder("Intel i7", "16GB").build();

        assertEquals("Intel i7", computer.getCpu());
        assertEquals("16GB", computer.getMemory());
    }

    /**
     * 验证可选字段默认值和链式设置。
     */
    @Test
    void shouldSetOptionalFieldsViaChaining() {
        Computer computer = new Computer.Builder("AMD Ryzen 9", "32GB")
                .storage("1TB SSD")
                .gpu("RTX 3080")
                .wifi(true)
                .bluetooth(true)
                .build();

        assertEquals("1TB SSD", computer.getStorage());
        assertEquals("RTX 3080", computer.getGpu());
        assertTrue(computer.isWifi());
        assertTrue(computer.isBluetooth());
    }

    /**
     * 验证必填字段为空时抛出异常。
     */
    @Test
    void shouldThrowExceptionWhenCpuIsNull() {
        assertThrows(IllegalArgumentException.class,
                () -> new Computer.Builder(null, "16GB").build());
    }

    /**
     * 验证可选字段默认值。
     */
    @Test
    void defaultOptionalFieldsShouldBeFalse() {
        Computer computer = new Computer.Builder("Intel i5", "8GB").build();

        assertNull(computer.getStorage());
        assertNull(computer.getGpu());
        assertFalse(computer.isWifi());
        assertFalse(computer.isBluetooth());
    }
}
