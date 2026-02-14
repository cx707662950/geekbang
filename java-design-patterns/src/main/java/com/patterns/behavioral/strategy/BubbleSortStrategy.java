package com.patterns.behavioral.strategy;

import java.util.Arrays;

/**
 * 策略模式 - 具体策略：冒泡排序
 *
 * <p>时间复杂度：O(n²)，空间复杂度：O(1)
 * 适合：小型数组，或几乎有序的数组
 */
public class BubbleSortStrategy implements SortStrategy {

    @Override
    public void sort(int[] arr) {
        System.out.println("[冒泡排序] 排序前: " + Arrays.toString(arr));
        int n = arr.length;

        // 外层循环：每轮将最大元素"冒泡"到末尾
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            // 内层循环：相邻元素比较和交换
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    // 交换相邻元素
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            // 优化：若本轮未发生交换，说明已排好序，提前结束
            if (!swapped) break;
        }

        System.out.println("[冒泡排序] 排序后: " + Arrays.toString(arr));
    }

    @Override
    public String getAlgorithmName() {
        return "冒泡排序 (Bubble Sort)";
    }
}
