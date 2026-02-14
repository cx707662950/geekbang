package com.patterns.behavioral.templatemethod;

/**
 * 模板方法模式 - 具体实现：MySQL 库间数据迁移
 *
 * <p>同一类型数据库之间迁移，格式转换简单（直接复制），
 * 通过覆盖 needsValidation() 跳过验证步骤（演示钩子方法的用法）。
 */
public class MySQLToMySQLMigration extends DataMigration {

    private final String sourceDb;
    private final String targetDb;
    private final String tableName;
    private final boolean skipValidation;

    /**
     * @param sourceDb       源数据库地址
     * @param targetDb       目标数据库地址
     * @param tableName      表名
     * @param skipValidation 是否跳过验证（如测试环境可跳过）
     */
    public MySQLToMySQLMigration(String sourceDb, String targetDb,
                                  String tableName, boolean skipValidation) {
        this.sourceDb = sourceDb;
        this.targetDb = targetDb;
        this.tableName = tableName;
        this.skipValidation = skipValidation;
    }

    @Override
    protected String getMigrationName() {
        return "MySQL(" + sourceDb + ")." + tableName
                + " → MySQL(" + targetDb + ")." + tableName;
    }

    @Override
    protected void connectToSource() {
        System.out.println("  [源MySQL] 连接到: " + sourceDb);
    }

    @Override
    protected Object readData() {
        System.out.println("  [源MySQL] 读取表 " + tableName + " 的全量数据");
        return "SELECT * FROM " + tableName + " 结果: 1000 条记录";
    }

    @Override
    protected Object transform(Object data) {
        // MySQL→MySQL 无需格式转换，直接返回
        System.out.println("  [格式转换] 同构数据库无需格式转换，直接使用");
        return data;
    }

    @Override
    protected void connectToTarget() {
        System.out.println("  [目标MySQL] 连接到: " + targetDb);
    }

    @Override
    protected void writeData(Object data) {
        System.out.println("  [目标MySQL] 批量写入 1000 条记录");
        System.out.println("  [目标MySQL] 写入完成！");
    }

    /**
     * 覆盖钩子方法：根据配置决定是否验证。
     * 测试环境可以跳过验证以提高迁移速度。
     */
    @Override
    protected boolean needsValidation() {
        if (skipValidation) {
            System.out.println("  [跳过验证] 已配置跳过验证步骤");
        }
        return !skipValidation;
    }
}
