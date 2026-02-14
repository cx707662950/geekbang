package com.patterns.structural.proxy;

/**
 * 代理模式 - 真实主题：真实图片加载器
 *
 * <p>这是实际执行图片加载的类，加载操作开销很大（模拟 IO 或网络请求）。
 * 通过代理，可以延迟到真正需要时才创建这个对象。
 */
public class RealImageLoader implements ImageLoader {

    private final String filePath;
    private String imageData; // 模拟加载的图片数据

    /**
     * 构造函数中立即从磁盘/网络加载图片数据（开销大）。
     *
     * @param filePath 图片文件路径
     */
    public RealImageLoader(String filePath) {
        this.filePath = filePath;
        loadFromDisk(); // 真实加载操作
    }

    /**
     * 模拟从磁盘加载图片（耗时操作）。
     */
    private void loadFromDisk() {
        System.out.println("[RealImageLoader] 正在从磁盘加载图片: " + filePath + " ...");
        // 模拟耗时加载
        this.imageData = "图片数据[" + filePath + "]";
        System.out.println("[RealImageLoader] 图片加载完成！");
    }

    @Override
    public void display(int width, int height) {
        System.out.println("[RealImageLoader] 显示图片: " + filePath
                + " (尺寸: " + width + "x" + height + ")");
    }

    @Override
    public String getFilePath() {
        return filePath;
    }
}
