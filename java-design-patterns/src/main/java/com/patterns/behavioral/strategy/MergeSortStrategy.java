package com.patterns.behavioral.strategy;

import java.util.Arrays;

/**
 * 策略模式 - 具体策略：归并排序
 *
 * <p>时间复杂度：O(n log n)（稳定），空间复杂度：O(n)
 * 适合：需要稳定排序，或外部排序（数据不全在内存中）
 */
public class MergeSortStrategy implements SortStrategy {

    @Override
    public void sort(int[] arr) {
        System.out.println("[归并排序] 排序前: " + Arrays.toString(arr));
        mergeSort(arr, 0, arr.length - 1);
        System.out.println("[归并排序] 排序后: " + Arrays.toString(arr));
    }

    /**
     * 归并排序：分治法实现。
     * 将数组不断二分，直到每个子数组只有一个元素，再逐层合并。
     */
    private void mergeSort(int[] arr, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2; // 防止 (left+right)/2 溢出
            mergeSort(arr, left, mid);            // 递归排序左半部分
            mergeSort(arr, mid + 1, right);       // 递归排序右半部分
            merge(arr, left, mid, right);         // 合并两个有序子数组
        }
    }

    /**
     * 合并两个有序子数组 arr[left..mid] 和 arr[mid+1..right]。
     */
    private void merge(int[] arr, int left, int mid, int right) {
        // 创建临时数组存储两个子数组
        int[] leftArr = Arrays.copyOfRange(arr, left, mid + 1);
        int[] rightArr = Arrays.copyOfRange(arr, mid + 1, right + 1);

        int i = 0, j = 0, k = left;

        // 比较并合并
        while (i < leftArr.length && j < rightArr.length) {
            if (leftArr[i] <= rightArr[j]) {
                arr[k++] = leftArr[i++];
            } else {
                arr[k++] = rightArr[j++];
            }
        }

        // 复制剩余元素
        while (i < leftArr.length) arr[k++] = leftArr[i++];
        while (j < rightArr.length) arr[k++] = rightArr[j++];
    }

    @Override
    public String getAlgorithmName() {
        return "归并排序 (Merge Sort)";
    }
}
