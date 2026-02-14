package com.patterns.behavioral;

import com.patterns.behavioral.strategy.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * 策略模式单元测试
 */
class StrategyTest {

    private static final int[] UNSORTED = {64, 34, 25, 12, 22, 11, 90};
    private static final int[] EXPECTED = {11, 12, 22, 25, 34, 64, 90};

    /**
     * 验证冒泡排序正确性。
     */
    @Test
    void bubbleSortShouldSortCorrectly() {
        int[] arr = UNSORTED.clone();
        new BubbleSortStrategy().sort(arr);
        assertArrayEquals(EXPECTED, arr);
    }

    /**
     * 验证快速排序正确性。
     */
    @Test
    void quickSortShouldSortCorrectly() {
        int[] arr = UNSORTED.clone();
        new QuickSortStrategy().sort(arr);
        assertArrayEquals(EXPECTED, arr);
    }

    /**
     * 验证归并排序正确性。
     */
    @Test
    void mergeSortShouldSortCorrectly() {
        int[] arr = UNSORTED.clone();
        new MergeSortStrategy().sort(arr);
        assertArrayEquals(EXPECTED, arr);
    }

    /**
     * 验证策略可在运行时切换。
     */
    @Test
    void sorterShouldSwitchStrategy() {
        Sorter sorter = new Sorter(new BubbleSortStrategy());

        int[] arr1 = UNSORTED.clone();
        sorter.sort(arr1);
        assertArrayEquals(EXPECTED, arr1);

        // 切换策略
        sorter.setStrategy(new QuickSortStrategy());
        int[] arr2 = UNSORTED.clone();
        sorter.sort(arr2);
        assertArrayEquals(EXPECTED, arr2);
    }
}
