package com.patterns.behavioral.templatemethod;

/**
 * 模板方法模式（Template Method Pattern）- 抽象类
 *
 * <p>意图：在一个方法中定义算法的骨架，将某些步骤延迟到子类中实现。
 * 模板方法使子类可以不改变算法的结构即可重定义该算法的某些特定步骤。
 *
 * <p>本示例模拟数据迁移流程：
 * 无论是 MySQL→MySQL 还是 MySQL→MongoDB 的迁移，
 * 流程骨架相同（读源→转换→写目标→验证），只有具体步骤不同。
 *
 * <p>适用场景：
 * <ul>
 *   <li>一次性实现算法的不变部分，子类实现可变行为</li>
 *   <li>各子类中公共行为应被提取到公共类以避免代码重复</li>
 *   <li>控制子类扩展（通过 hook 方法）</li>
 * </ul>
 *
 * <p>与策略模式的区别：
 * <ul>
 *   <li>模板方法：基于继承，父类定义骨架，子类填充细节</li>
 *   <li>策略模式：基于组合，通过接口在运行时替换完整算法</li>
 * </ul>
 *
 * <p>好莱坞原则：Don't call us, we'll call you.
 * 父类（模板）调用子类方法，而不是子类调用父类。
 */
public abstract class DataMigration {

    /**
     * 模板方法（Template Method）- 定义迁移流程骨架。
     *
     * <p>此方法用 final 修饰，防止子类覆盖流程骨架，
     * 确保所有迁移操作都遵循相同的步骤顺序。
     */
    public final void migrate() {
        System.out.println("\n==============================");
        System.out.println("开始数据迁移: " + getMigrationName());
        System.out.println("==============================");

        connectToSource();            // 步骤1：连接源数据库（子类实现）
        Object data = readData();     // 步骤2：读取数据（子类实现）
        Object converted = transform(data); // 步骤3：数据转换（子类实现）
        connectToTarget();            // 步骤4：连接目标数据库（子类实现）
        writeData(converted);         // 步骤5：写入目标（子类实现）

        // 步骤6：验证（钩子方法，子类可选择是否覆盖）
        if (needsValidation()) {
            validate();
        }

        disconnect();                 // 步骤7：断开连接（父类提供默认实现）
        System.out.println("迁移完成！");
        System.out.println("==============================\n");
    }

    // ==================== 抽象步骤（子类必须实现）====================

    /** 获取迁移任务名称（用于日志显示）。 */
    protected abstract String getMigrationName();

    /** 连接到源数据库。 */
    protected abstract void connectToSource();

    /**
     * 从源数据库读取数据。
     *
     * @return 读取的原始数据
     */
    protected abstract Object readData();

    /**
     * 转换数据格式（如 SQL→NoSQL 格式转换）。
     *
     * @param data 原始数据
     * @return 转换后的数据
     */
    protected abstract Object transform(Object data);

    /** 连接到目标数据库。 */
    protected abstract void connectToTarget();

    /**
     * 将转换后的数据写入目标数据库。
     *
     * @param data 转换后的数据
     */
    protected abstract void writeData(Object data);

    // ==================== 钩子方法（Hook）- 子类可选择覆盖 ====================

    /**
     * 钩子方法：是否需要验证（默认开启）。
     *
     * <p>子类可覆盖此方法来跳过验证步骤（如测试环境）。
     *
     * @return true 表示需要验证
     */
    protected boolean needsValidation() {
        return true; // 默认执行验证
    }

    /** 验证迁移结果（默认简单验证，子类可覆盖）。 */
    protected void validate() {
        System.out.println("  [验证] 执行数据完整性验证...");
        System.out.println("  [验证] 验证通过！");
    }

    // ==================== 固定步骤（父类实现，子类无需覆盖）====================

    /** 断开所有连接（通用实现，所有迁移任务相同）。 */
    private void disconnect() {
        System.out.println("  [通用] 断开源和目标数据库连接");
    }
}
