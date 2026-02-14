package com.patterns.structural.proxy;

/**
 * 代理模式 - 代理主题：图片加载器代理（虚代理/懒加载代理）
 *
 * <p>虚代理的核心思想：
 * 构造代理时不创建真实对象，只有在第一次调用 display() 时才创建 RealImageLoader。
 * 这样对于从未被显示的图片，就节省了加载开销。
 *
 * <p>工作流程：
 * <pre>
 * 客户端 ---display()---> ProxyImageLoader
 *                              |
 *              第一次调用：    创建 RealImageLoader（加载图片）
 *              后续调用：      直接调用 RealImageLoader.display()
 * </pre>
 */
public class ProxyImageLoader implements ImageLoader {

    private final String filePath;

    /**
     * 真实对象的引用，初始为 null。
     * 只有在真正需要时才创建（懒加载）。
     */
    private RealImageLoader realImageLoader;

    /**
     * 构造代理时不加载图片（轻量级，快速）。
     *
     * @param filePath 图片文件路径
     */
    public ProxyImageLoader(String filePath) {
        this.filePath = filePath;
        System.out.println("[ProxyImageLoader] 创建代理（尚未加载图片）: " + filePath);
    }

    /**
     * 显示图片：首次调用时才创建真实对象（懒加载）。
     *
     * <p>代理在这里可以加入额外逻辑：
     * <ul>
     *   <li>延迟初始化（本示例）</li>
     *   <li>访问控制（检查权限）</li>
     *   <li>日志记录</li>
     *   <li>缓存（避免重复加载）</li>
     * </ul>
     *
     * @param width  显示宽度
     * @param height 显示高度
     */
    @Override
    public void display(int width, int height) {
        // 懒加载：第一次调用时才创建真实对象
        if (realImageLoader == null) {
            System.out.println("[ProxyImageLoader] 首次显示，触发真实加载...");
            realImageLoader = new RealImageLoader(filePath);
        } else {
            System.out.println("[ProxyImageLoader] 使用已缓存的图片对象");
        }
        // 委托给真实对象执行
        realImageLoader.display(width, height);
    }

    @Override
    public String getFilePath() {
        return filePath;
    }
}
