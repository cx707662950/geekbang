package com.patterns.structural.proxy;

/**
 * 代理模式（Proxy Pattern）- 主题接口
 *
 * <p>意图：为其他对象提供一个代理以控制对这个对象的访问。
 *
 * <p>代理模式的主要类型：
 * <ul>
 *   <li><b>虚代理（Virtual Proxy）</b>：延迟创建开销大的对象（本示例）</li>
 *   <li><b>保护代理（Protection Proxy）</b>：控制对对象的访问权限</li>
 *   <li><b>远程代理（Remote Proxy）</b>：代表远程对象（如 RPC）</li>
 *   <li><b>缓存代理（Cache Proxy）</b>：缓存代价高的操作结果</li>
 * </ul>
 *
 * <p>与装饰者模式的区别：
 * <ul>
 *   <li>代理：控制对对象的访问（可能限制访问）</li>
 *   <li>装饰者：增强对象的功能（只增加，不限制）</li>
 * </ul>
 *
 * <p>Java 中的代理：
 * <ul>
 *   <li>静态代理：本示例，编译时确定</li>
 *   <li>动态代理：{@link java.lang.reflect.Proxy}，运行时生成（Spring AOP 的基础）</li>
 *   <li>CGLIB：字节码增强，无需接口</li>
 * </ul>
 */
public interface ImageLoader {

    /**
     * 显示图片。
     *
     * @param width  显示宽度
     * @param height 显示高度
     */
    void display(int width, int height);

    /**
     * 获取图片文件路径。
     *
     * @return 图片路径
     */
    String getFilePath();
}
