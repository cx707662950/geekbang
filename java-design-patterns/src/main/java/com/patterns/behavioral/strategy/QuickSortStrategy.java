package com.patterns.behavioral.strategy;

import java.util.Arrays;

/**
 * 策略模式 - 具体策略：快速排序
 *
 * <p>时间复杂度：平均 O(n log n)，最坏 O(n²)，空间复杂度：O(log n)
 * 适合：大型数组，实际中最常用的排序算法之一
 */
public class QuickSortStrategy implements SortStrategy {

    @Override
    public void sort(int[] arr) {
        System.out.println("[快速排序] 排序前: " + Arrays.toString(arr));
        quickSort(arr, 0, arr.length - 1);
        System.out.println("[快速排序] 排序后: " + Arrays.toString(arr));
    }

    /**
     * 快速排序递归实现。
     *
     * @param arr  数组
     * @param low  左边界（含）
     * @param high 右边界（含）
     */
    private void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            // 分区操作：返回基准元素的最终位置
            int pivotIndex = partition(arr, low, high);
            // 递归排序基准左侧
            quickSort(arr, low, pivotIndex - 1);
            // 递归排序基准右侧
            quickSort(arr, pivotIndex + 1, high);
        }
    }

    /**
     * 分区操作（Lomuto 分区方案）：
     * 选取最右元素为基准，将小于基准的元素移到左侧，大于基准的移到右侧。
     *
     * @param arr  数组
     * @param low  左边界
     * @param high 右边界（同时是基准元素位置）
     * @return 基准元素排好序后的位置
     */
    private int partition(int[] arr, int low, int high) {
        int pivot = arr[high]; // 选取最右元素为基准
        int i = low - 1;       // i 指向比基准小的元素的最右位置

        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;
                // 将比基准小的元素换到左侧
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        // 将基准元素放到最终位置
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }

    @Override
    public String getAlgorithmName() {
        return "快速排序 (Quick Sort)";
    }
}
