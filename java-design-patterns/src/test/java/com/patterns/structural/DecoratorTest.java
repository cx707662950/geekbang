package com.patterns.structural;

import com.patterns.structural.decorator.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * 装饰者模式单元测试
 */
class DecoratorTest {

    /**
     * 验证基础咖啡价格和描述。
     */
    @Test
    void baseCoffeeShouldHaveCorrectCost() {
        Coffee coffee = new Espresso();
        assertEquals(15.0, coffee.getCost(), 0.001);
        assertEquals("浓缩咖啡(Espresso)", coffee.getDescription());
    }

    /**
     * 验证单层装饰价格叠加。
     */
    @Test
    void milkDecoratorShouldAddCost() {
        Coffee coffee = new MilkDecorator(new Espresso());
        assertEquals(18.0, coffee.getCost(), 0.001); // 15 + 3
        assertTrue(coffee.getDescription().contains("牛奶"));
    }

    /**
     * 验证多层装饰价格正确累加。
     */
    @Test
    void multipleDecoratorsShouldAccumulateCost() {
        Coffee coffee = new Espresso();
        coffee = new MilkDecorator(coffee);    // +3 = 18
        coffee = new WhipDecorator(coffee);    // +5 = 23
        coffee = new SugarDecorator(coffee);   // +1.5 = 24.5

        assertEquals(24.5, coffee.getCost(), 0.001);
        assertTrue(coffee.getDescription().contains("牛奶"));
        assertTrue(coffee.getDescription().contains("奶泡"));
        assertTrue(coffee.getDescription().contains("糖"));
    }
}
