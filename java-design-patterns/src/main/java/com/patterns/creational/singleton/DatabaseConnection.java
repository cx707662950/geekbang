package com.patterns.creational.singleton;

/**
 * 单例模式（Singleton Pattern）- 双重检查锁（Double-Checked Locking）实现
 *
 * <p>意图：确保一个类只有一个实例，并提供一个全局访问点。
 *
 * <p>适用场景：
 * <ul>
 *   <li>需要共享资源，如数据库连接池、线程池</li>
 *   <li>需要全局配置管理</li>
 *   <li>日志管理器</li>
 * </ul>
 *
 * <p>优点：
 * <ul>
 *   <li>内存中只存在一个实例，节省内存</li>
 *   <li>避免对资源的多重占用</li>
 *   <li>提供全局访问点</li>
 * </ul>
 *
 * <p>缺点：
 * <ul>
 *   <li>违反了单一职责原则（既管理自身生命周期，又完成业务逻辑）</li>
 *   <li>在多线程环境下实现较复杂</li>
 *   <li>难以扩展和测试</li>
 * </ul>
 */
public class DatabaseConnection {

    /**
     * 唯一实例，使用 volatile 保证多线程可见性和禁止指令重排序。
     * volatile 关键字确保：
     * 1. 写操作对其他线程立即可见
     * 2. 防止 JVM 对对象初始化进行指令重排序，避免返回半初始化的实例
     */
    private static volatile DatabaseConnection instance;

    /** 模拟数据库连接 URL */
    private final String url;

    /**
     * 私有构造函数，防止外部直接实例化。
     * 这是单例模式的核心约束，强制使用 {@link #getInstance()} 获取实例。
     */
    private DatabaseConnection() {
        // 模拟数据库连接初始化（实际中可读取配置文件）
        this.url = "jdbc:mysql://localhost:3306/mydb";
        System.out.println("[DatabaseConnection] 初始化数据库连接: " + url);
    }

    /**
     * 获取单例实例（双重检查锁实现）。
     *
     * <p>双重检查的原因：
     * <ol>
     *   <li>外层检查：避免每次调用都进入同步块，提升性能</li>
     *   <li>同步块：确保只有一个线程能创建实例</li>
     *   <li>内层检查：防止多个线程同时通过外层检查后重复创建实例</li>
     * </ol>
     *
     * @return 全局唯一的 DatabaseConnection 实例
     */
    public static DatabaseConnection getInstance() {
        // 第一次检查：不加锁，快速返回已有实例（大多数情况走这里）
        if (instance == null) {
            // 同步块：只有 instance 为 null 时才进入，保证线程安全
            synchronized (DatabaseConnection.class) {
                // 第二次检查：防止多线程重复创建
                if (instance == null) {
                    instance = new DatabaseConnection();
                }
            }
        }
        return instance;
    }

    /**
     * 执行数据库查询（模拟）。
     *
     * @param sql SQL 查询语句
     * @return 查询结果（模拟）
     */
    public String query(String sql) {
        System.out.println("[DatabaseConnection] 执行查询: " + sql + " (连接: " + url + ")");
        return "查询结果: [" + sql + "]";
    }

    /** 获取数据库连接 URL */
    public String getUrl() {
        return url;
    }
}
