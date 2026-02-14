package com.patterns.creational.builder;

/**
 * 建造者模式（Builder Pattern）- 产品类
 *
 * <p>意图：将一个复杂对象的构建与它的表示分离，使同样的构建过程可以创建不同的表示。
 *
 * <p>适用场景：
 * <ul>
 *   <li>对象有很多可选参数，使用构造函数会导致"重叠构造函数"问题</li>
 *   <li>需要构建不同类型的对象，而构建步骤相似</li>
 *   <li>需要保证对象在构建完成后是一致的（不可变对象）</li>
 * </ul>
 *
 * <p>优点：
 * <ul>
 *   <li>参数清晰，可读性强（链式调用）</li>
 *   <li>可以精细控制构建过程</li>
 *   <li>同样的构建过程可产生不同产品</li>
 * </ul>
 *
 * <p>与 Lombok @Builder 的关系：
 * Lombok 的 @Builder 注解底层原理即此模式，可减少样板代码。
 */
public class Computer {

    // 必填字段 - final 确保不可变
    private final String cpu;        // CPU 型号
    private final String memory;     // 内存大小

    // 可选字段
    private final String storage;    // 存储设备
    private final String gpu;        // 显卡
    private final boolean wifi;      // 是否有 WiFi
    private final boolean bluetooth; // 是否有蓝牙

    /**
     * 私有构造函数，只能通过 Builder 创建实例。
     * 这样确保对象在创建时就是完整的。
     *
     * @param builder 建造者实例
     */
    private Computer(Builder builder) {
        this.cpu = builder.cpu;
        this.memory = builder.memory;
        this.storage = builder.storage;
        this.gpu = builder.gpu;
        this.wifi = builder.wifi;
        this.bluetooth = builder.bluetooth;
    }

    // ==================== Getter 方法 ====================

    public String getCpu() { return cpu; }
    public String getMemory() { return memory; }
    public String getStorage() { return storage; }
    public String getGpu() { return gpu; }
    public boolean isWifi() { return wifi; }
    public boolean isBluetooth() { return bluetooth; }

    @Override
    public String toString() {
        return "Computer{\n"
                + "  CPU: " + cpu + "\n"
                + "  内存: " + memory + "\n"
                + "  存储: " + (storage != null ? storage : "无") + "\n"
                + "  显卡: " + (gpu != null ? gpu : "集成显卡") + "\n"
                + "  WiFi: " + (wifi ? "有" : "无") + "\n"
                + "  蓝牙: " + (bluetooth ? "有" : "无") + "\n"
                + "}";
    }

    // ==================== 内部 Builder 类 ====================

    /**
     * 建造者类，负责逐步设置 Computer 的各个属性。
     *
     * <p>使用方式（链式调用）：
     * <pre>{@code
     * Computer computer = new Computer.Builder("Intel i9", "32GB")
     *     .storage("1TB SSD")
     *     .gpu("RTX 4090")
     *     .wifi(true)
     *     .build();
     * }</pre>
     */
    public static class Builder {

        // 必填字段
        private final String cpu;
        private final String memory;

        // 可选字段（设置默认值）
        private String storage;
        private String gpu;
        private boolean wifi = false;
        private boolean bluetooth = false;

        /**
         * Builder 构造函数，接受必填字段。
         * 将必填字段放在构造函数中，确保对象有效性。
         *
         * @param cpu    CPU 型号（必填）
         * @param memory 内存大小（必填）
         */
        public Builder(String cpu, String memory) {
            if (cpu == null || cpu.isEmpty()) {
                throw new IllegalArgumentException("CPU 不能为空");
            }
            if (memory == null || memory.isEmpty()) {
                throw new IllegalArgumentException("内存不能为空");
            }
            this.cpu = cpu;
            this.memory = memory;
        }

        /**
         * 设置存储设备。
         *
         * @param storage 存储设备描述，如 "1TB SSD"
         * @return this，支持链式调用
         */
        public Builder storage(String storage) {
            this.storage = storage;
            return this; // 返回 this 支持链式调用
        }

        /**
         * 设置独立显卡。
         *
         * @param gpu 显卡型号，如 "RTX 4090"
         * @return this，支持链式调用
         */
        public Builder gpu(String gpu) {
            this.gpu = gpu;
            return this;
        }

        /**
         * 设置是否包含 WiFi 模块。
         *
         * @param wifi true 表示有 WiFi
         * @return this，支持链式调用
         */
        public Builder wifi(boolean wifi) {
            this.wifi = wifi;
            return this;
        }

        /**
         * 设置是否包含蓝牙模块。
         *
         * @param bluetooth true 表示有蓝牙
         * @return this，支持链式调用
         */
        public Builder bluetooth(boolean bluetooth) {
            this.bluetooth = bluetooth;
            return this;
        }

        /**
         * 构建 Computer 实例。
         * 所有属性设置完毕后调用此方法创建最终对象。
         *
         * @return 新建的 Computer 实例
         */
        public Computer build() {
            return new Computer(this);
        }
    }
}
