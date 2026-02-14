# Java 设计模式示例工程

本工程涵盖 GoF（Gang of Four）23 种设计模式中的 12 种核心模式，代码注释详细，附带单元测试。

## 项目结构

```
java-design-patterns/
├── src/main/java/com/patterns/
│   ├── Main.java                          # 演示主程序
│   ├── creational/                        # 创建型模式
│   │   ├── singleton/DatabaseConnection   # 单例模式（双重检查锁）
│   │   ├── factory/AnimalFactory          # 工厂模式
│   │   ├── builder/Computer              # 建造者模式
│   │   └── prototype/Shape               # 原型模式
│   ├── structural/                        # 结构型模式
│   │   ├── adapter/MediaAdapter          # 适配器模式
│   │   ├── decorator/CoffeeDecorator     # 装饰者模式
│   │   ├── facade/HomeTheaterFacade      # 外观模式
│   │   └── proxy/ProxyImageLoader        # 代理模式（虚代理）
│   └── behavioral/                        # 行为型模式
│       ├── observer/EventChannel          # 观察者模式
│       ├── strategy/SortStrategy          # 策略模式（3种排序算法）
│       ├── command/TextEditor             # 命令模式（支持撤销/重做）
│       └── templatemethod/DataMigration   # 模板方法模式
└── src/test/java/com/patterns/           # 单元测试
```

## 设计模式概览

### 创建型模式（Creational Patterns）

| 模式 | 示例场景 | 核心类 |
|------|----------|--------|
| 单例（Singleton） | 数据库连接管理 | `DatabaseConnection` |
| 工厂方法（Factory Method） | 动物工厂 | `AnimalFactory` |
| 建造者（Builder） | 电脑配置构建 | `Computer.Builder` |
| 原型（Prototype） | 图形克隆 | `Shape.clone()` |

### 结构型模式（Structural Patterns）

| 模式 | 示例场景 | 核心类 |
|------|----------|--------|
| 适配器（Adapter） | 媒体格式适配 | `MediaAdapter` |
| 装饰者（Decorator） | 咖啡配料叠加 | `CoffeeDecorator` |
| 外观（Facade） | 家庭影院控制 | `HomeTheaterFacade` |
| 代理（Proxy） | 图片懒加载 | `ProxyImageLoader` |

### 行为型模式（Behavioral Patterns）

| 模式 | 示例场景 | 核心类 |
|------|----------|--------|
| 观察者（Observer） | 新闻订阅推送 | `EventChannel` |
| 策略（Strategy） | 排序算法切换 | `Sorter` + `SortStrategy` |
| 命令（Command） | 文本编辑器 Undo/Redo | `TextEditor` |
| 模板方法（Template Method） | 数据库迁移流程 | `DataMigration` |

## 运行方式

```bash
# 编译并运行演示
mvn compile exec:java -Dexec.mainClass="com.patterns.Main"

# 运行单元测试
mvn test
```

## 设计原则

本工程代码遵循以下设计原则：

- **开闭原则（OCP）**：对扩展开放，对修改关闭（策略、装饰者）
- **依赖倒置原则（DIP）**：依赖抽象而非具体实现
- **单一职责原则（SRP）**：每个类只有一个变化的理由
- **里氏替换原则（LSP）**：子类可以替换父类（适配器、代理）
- **好莱坞原则**：不要调用我们，我们会调用你（模板方法）
