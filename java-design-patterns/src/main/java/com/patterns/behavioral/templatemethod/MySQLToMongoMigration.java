package com.patterns.behavioral.templatemethod;

/**
 * 模板方法模式 - 具体实现：MySQL 迁移到 MongoDB
 *
 * <p>实现从关系型数据库迁移到文档型数据库的具体步骤。
 * 需要处理数据格式转换（行记录→JSON文档）。
 */
public class MySQLToMongoMigration extends DataMigration {

    private final String mysqlHost;
    private final String mongoHost;
    private final String tableName;

    public MySQLToMongoMigration(String mysqlHost, String mongoHost, String tableName) {
        this.mysqlHost = mysqlHost;
        this.mongoHost = mongoHost;
        this.tableName = tableName;
    }

    @Override
    protected String getMigrationName() {
        return "MySQL(" + mysqlHost + ")." + tableName + " → MongoDB(" + mongoHost + ")";
    }

    @Override
    protected void connectToSource() {
        System.out.println("  [MySQL连接] 连接到 MySQL: " + mysqlHost);
        System.out.println("  [MySQL连接] 连接成功，选择表: " + tableName);
    }

    @Override
    protected Object readData() {
        System.out.println("  [MySQL读取] 执行 SELECT * FROM " + tableName);
        // 模拟返回 SQL 行数据
        String sqlData = "[行1:{id:1, name:'Alice'}, 行2:{id:2, name:'Bob'}]";
        System.out.println("  [MySQL读取] 读取到 2 条记录: " + sqlData);
        return sqlData;
    }

    @Override
    protected Object transform(Object data) {
        System.out.println("  [格式转换] 将 SQL 行记录转换为 MongoDB 文档格式");
        // 模拟 SQL→JSON 格式转换
        String mongoData = "[{_id:ObjectId('1'), name:'Alice'}, {_id:ObjectId('2'), name:'Bob'}]";
        System.out.println("  [格式转换] 转换完成: " + mongoData);
        return mongoData;
    }

    @Override
    protected void connectToTarget() {
        System.out.println("  [MongoDB连接] 连接到 MongoDB: " + mongoHost);
        System.out.println("  [MongoDB连接] 连接成功，选择集合: " + tableName);
    }

    @Override
    protected void writeData(Object data) {
        System.out.println("  [MongoDB写入] 执行 insertMany()，写入 2 个文档");
        System.out.println("  [MongoDB写入] 写入成功！");
    }

    /**
     * 覆盖钩子方法：MySQL→MongoDB 需要特殊的跨数据库验证。
     */
    @Override
    protected void validate() {
        System.out.println("  [特殊验证] 执行跨数据库一致性验证");
        System.out.println("  [特殊验证] MySQL 记录数 = MongoDB 文档数: 2 = 2，验证通过！");
    }
}
