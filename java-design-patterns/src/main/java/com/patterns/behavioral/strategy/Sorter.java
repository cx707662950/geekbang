package com.patterns.behavioral.strategy;

/**
 * 策略模式 - 上下文（Context）
 *
 * <p>持有策略接口的引用，客户端通过上下文来使用策略。
 * 上下文负责在运行时切换策略，客户端无需了解策略的具体实现。
 */
public class Sorter {

    /**
     * 当前使用的排序策略。
     * 通过接口引用实现多态，可以在运行时替换具体实现。
     */
    private SortStrategy strategy;

    /**
     * 构造时注入初始策略。
     *
     * @param strategy 排序策略
     */
    public Sorter(SortStrategy strategy) {
        this.strategy = strategy;
        System.out.println("[Sorter] 使用策略: " + strategy.getAlgorithmName());
    }

    /**
     * 在运行时切换排序策略（策略模式的核心优势）。
     *
     * <p>例如：根据数组大小动态选择最优算法：
     * <ul>
     *   <li>小数组（< 10）：冒泡排序</li>
     *   <li>大数组（>= 10）：快速排序或归并排序</li>
     * </ul>
     *
     * @param strategy 新的排序策略
     */
    public void setStrategy(SortStrategy strategy) {
        System.out.println("[Sorter] 切换策略: " + strategy.getAlgorithmName());
        this.strategy = strategy;
    }

    /**
     * 执行排序，委托给当前策略。
     *
     * @param arr 要排序的数组
     */
    public void sort(int[] arr) {
        strategy.sort(arr);
    }
}
