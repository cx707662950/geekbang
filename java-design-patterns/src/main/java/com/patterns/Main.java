package com.patterns;

import com.patterns.behavioral.command.Document;
import com.patterns.behavioral.command.InsertTextCommand;
import com.patterns.behavioral.command.TextEditor;
import com.patterns.behavioral.observer.EventChannel;
import com.patterns.behavioral.observer.NewsReader;
import com.patterns.behavioral.strategy.BubbleSortStrategy;
import com.patterns.behavioral.strategy.MergeSortStrategy;
import com.patterns.behavioral.strategy.QuickSortStrategy;
import com.patterns.behavioral.strategy.Sorter;
import com.patterns.behavioral.templatemethod.MySQLToMongoMigration;
import com.patterns.behavioral.templatemethod.MySQLToMySQLMigration;
import com.patterns.creational.builder.Computer;
import com.patterns.creational.factory.Animal;
import com.patterns.creational.factory.AnimalFactory;
import com.patterns.creational.prototype.Circle;
import com.patterns.creational.prototype.Rectangle;
import com.patterns.creational.prototype.Shape;
import com.patterns.creational.singleton.DatabaseConnection;
import com.patterns.structural.adapter.MediaAdapter;
import com.patterns.structural.adapter.MediaPlayer;
import com.patterns.structural.decorator.Coffee;
import com.patterns.structural.decorator.Espresso;
import com.patterns.structural.decorator.MilkDecorator;
import com.patterns.structural.decorator.SugarDecorator;
import com.patterns.structural.decorator.WhipDecorator;
import com.patterns.structural.facade.DvdPlayer;
import com.patterns.structural.facade.HomeTheaterFacade;
import com.patterns.structural.facade.Lights;
import com.patterns.structural.facade.Projector;
import com.patterns.structural.facade.SoundSystem;
import com.patterns.structural.proxy.ImageLoader;
import com.patterns.structural.proxy.ProxyImageLoader;

/**
 * Java 设计模式示例工程 - 主程序入口
 *
 * <p>演示所有已实现的设计模式：
 *
 * <h2>创建型模式（Creational Patterns）</h2>
 * <ul>
 *   <li>单例模式（Singleton）</li>
 *   <li>工厂模式（Factory Method）</li>
 *   <li>建造者模式（Builder）</li>
 *   <li>原型模式（Prototype）</li>
 * </ul>
 *
 * <h2>结构型模式（Structural Patterns）</h2>
 * <ul>
 *   <li>适配器模式（Adapter）</li>
 *   <li>装饰者模式（Decorator）</li>
 *   <li>外观模式（Facade）</li>
 *   <li>代理模式（Proxy）</li>
 * </ul>
 *
 * <h2>行为型模式（Behavioral Patterns）</h2>
 * <ul>
 *   <li>观察者模式（Observer）</li>
 *   <li>策略模式（Strategy）</li>
 *   <li>命令模式（Command）</li>
 *   <li>模板方法模式（Template Method）</li>
 * </ul>
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║      Java 设计模式示例工程演示           ║");
        System.out.println("╚══════════════════════════════════════════╝");

        // ========== 创建型模式 ==========
        demonstrateSingleton();
        demonstrateFactory();
        demonstrateBuilder();
        demonstratePrototype();

        // ========== 结构型模式 ==========
        demonstrateAdapter();
        demonstrateDecorator();
        demonstrateFacade();
        demonstrateProxy();

        // ========== 行为型模式 ==========
        demonstrateObserver();
        demonstrateStrategy();
        demonstrateCommand();
        demonstrateTemplateMethod();

        System.out.println("\n╔══════════════════════════════════════════╗");
        System.out.println("║         所有模式演示完成！               ║");
        System.out.println("╚══════════════════════════════════════════╝");
    }

    // ==================== 创建型模式演示 ====================

    private static void demonstrateSingleton() {
        printHeader("1. 单例模式（Singleton Pattern）");

        DatabaseConnection conn1 = DatabaseConnection.getInstance();
        DatabaseConnection conn2 = DatabaseConnection.getInstance();

        // 验证两次获取的是同一个实例
        System.out.println("conn1 == conn2: " + (conn1 == conn2)); // 应为 true
        conn1.query("SELECT * FROM users");
    }

    private static void demonstrateFactory() {
        printHeader("2. 工厂模式（Factory Method Pattern）");

        Animal dog = AnimalFactory.createAnimal("dog", "旺财");
        Animal cat = AnimalFactory.createAnimal("cat", "咪咪");

        System.out.println(dog.speak());
        System.out.println(cat.speak());
    }

    private static void demonstrateBuilder() {
        printHeader("3. 建造者模式（Builder Pattern）");

        // 使用链式调用构建不同配置的电脑
        Computer gamingPC = new Computer.Builder("Intel i9-13900K", "64GB DDR5")
                .storage("2TB NVMe SSD")
                .gpu("RTX 4090")
                .wifi(true)
                .bluetooth(true)
                .build();

        Computer officePC = new Computer.Builder("Intel i5-13400", "16GB DDR4")
                .storage("512GB SSD")
                .wifi(true)
                .build();

        System.out.println("游戏电脑配置:\n" + gamingPC);
        System.out.println("办公电脑配置:\n" + officePC);
    }

    private static void demonstratePrototype() {
        printHeader("4. 原型模式（Prototype Pattern）");

        // 创建原型对象
        Circle originalCircle = new Circle("红色", 5.0);
        System.out.println("原型: " + originalCircle);

        // 克隆（无需了解具体类型）
        Shape clonedShape = originalCircle.clone();
        clonedShape.setColor("蓝色"); // 修改副本不影响原型
        System.out.println("克隆（修改颜色后）: " + clonedShape);
        System.out.println("原型（未变化）: " + originalCircle);

        // 克隆矩形
        Rectangle rect = new Rectangle("绿色", 4.0, 6.0);
        Rectangle clonedRect = (Rectangle) rect.clone();
        System.out.println("原型矩形: " + rect);
        System.out.println("克隆矩形: " + clonedRect);
    }

    // ==================== 结构型模式演示 ====================

    private static void demonstrateAdapter() {
        printHeader("5. 适配器模式（Adapter Pattern）");

        // 通过适配器，用统一的 MediaPlayer 接口播放不同格式
        MediaPlayer vlcAdapter = new MediaAdapter("vlc");
        MediaPlayer mp4Adapter = new MediaAdapter("mp4");

        vlcAdapter.play("电影.vlc");
        mp4Adapter.play("纪录片.mp4");
    }

    private static void demonstrateDecorator() {
        printHeader("6. 装饰者模式（Decorator Pattern）");

        // 基础咖啡
        Coffee coffee = new Espresso();
        System.out.println(coffee.getDescription() + " -> ¥" + coffee.getCost());

        // 加牛奶
        coffee = new MilkDecorator(coffee);
        System.out.println(coffee.getDescription() + " -> ¥" + coffee.getCost());

        // 再加奶泡
        coffee = new WhipDecorator(coffee);
        System.out.println(coffee.getDescription() + " -> ¥" + coffee.getCost());

        // 再加糖（叠加了 3 层装饰）
        coffee = new SugarDecorator(coffee);
        System.out.println(coffee.getDescription() + " -> ¥" + coffee.getCost());
    }

    private static void demonstrateFacade() {
        printHeader("7. 外观模式（Facade Pattern）");

        // 创建子系统（复杂，通常由外观隐藏）
        HomeTheaterFacade theater = new HomeTheaterFacade(
                new Projector(), new SoundSystem(), new DvdPlayer(), new Lights());

        // 客户端只需调用简单的外观方法
        theater.watchMovie("星际穿越");
        theater.endMovie();
    }

    private static void demonstrateProxy() {
        printHeader("8. 代理模式（Proxy Pattern）");

        // 创建代理（此时未加载真实图片）
        ImageLoader image1 = new ProxyImageLoader("/images/large_photo.jpg");
        ImageLoader image2 = new ProxyImageLoader("/images/another_photo.jpg");

        System.out.println("\n-- 图片 image2 从未被访问（节省了加载开销）--");
        System.out.println("\n-- 第一次访问 image1（触发懒加载）--");
        image1.display(800, 600);

        System.out.println("\n-- 第二次访问 image1（使用缓存）--");
        image1.display(1920, 1080);
    }

    // ==================== 行为型模式演示 ====================

    private static void demonstrateObserver() {
        printHeader("9. 观察者模式（Observer Pattern）");

        EventChannel<String> newsChannel = new EventChannel<>("央视新闻");

        NewsReader reader1 = new NewsReader("张三");
        NewsReader reader2 = new NewsReader("李四");
        NewsReader reader3 = new NewsReader("王五");

        // 订阅不同类型新闻
        newsChannel.subscribe("头条", reader1);
        newsChannel.subscribe("头条", reader2);
        newsChannel.subscribe("体育", reader2);
        newsChannel.subscribe("体育", reader3);

        // 发布新闻，观察者自动收到通知
        newsChannel.publish("头条", "重大国际新闻！");
        newsChannel.publish("体育", "中国女排获得世界冠军！");

        // 取消订阅后不再收到通知
        newsChannel.unsubscribe("头条", reader1);
        newsChannel.publish("头条", "又一条头条新闻（张三不再收到）");
    }

    private static void demonstrateStrategy() {
        printHeader("10. 策略模式（Strategy Pattern）");

        int[] data1 = {64, 34, 25, 12, 22, 11, 90};
        int[] data2 = {5, 3, 8, 4, 2, 9, 1, 7, 6};

        // 使用冒泡排序
        Sorter sorter = new Sorter(new BubbleSortStrategy());
        sorter.sort(data1.clone());

        // 运行时切换为快速排序
        sorter.setStrategy(new QuickSortStrategy());
        sorter.sort(data2.clone());

        // 运行时切换为归并排序
        sorter.setStrategy(new MergeSortStrategy());
        sorter.sort(new int[]{38, 27, 43, 3, 9, 82, 10});
    }

    private static void demonstrateCommand() {
        printHeader("11. 命令模式（Command Pattern）");

        Document doc = new Document();
        TextEditor editor = new TextEditor();

        // 执行一系列命令
        editor.executeCommand(new InsertTextCommand(doc, "Hello, "));
        editor.executeCommand(new InsertTextCommand(doc, "Design "));
        editor.executeCommand(new InsertTextCommand(doc, "Patterns!"));

        editor.printHistory();

        // 撤销操作
        editor.undo(); // 撤销 "Patterns!"
        editor.undo(); // 撤销 "Design "

        // 重做操作
        editor.redo(); // 重做 "Design "
    }

    private static void demonstrateTemplateMethod() {
        printHeader("12. 模板方法模式（Template Method Pattern）");

        // 两种不同的迁移任务，但骨架相同
        new MySQLToMySQLMigration(
                "prod-db-01:3306",
                "backup-db-01:3306",
                "user_orders",
                false // 生产环境：执行验证
        ).migrate();

        new MySQLToMongoMigration(
                "prod-db-01:3306",
                "mongo-01:27017",
                "products"
        ).migrate();
    }

    // ==================== 工具方法 ====================

    /**
     * 打印章节标题（用于分隔不同模式的演示）。
     *
     * @param title 章节标题
     */
    private static void printHeader(String title) {
        System.out.println("\n\n┌─────────────────────────────────────────┐");
        System.out.printf("│ %-41s│%n", title);
        System.out.println("└─────────────────────────────────────────┘");
    }
}
