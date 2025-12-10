package com.example.casper.jnuexperiment2025;

// 打卡点数据类：存储打卡点的名称、经纬度、分类等信息
public class CheckInPoint {
    // 打卡点名称（比如“珠海公司”）
    private final String name;
    // 纬度（比如22.5429）
    private final double latitude;
    // 经度（比如113.9417）
    private final double longitude;
    // 分类（比如“工作”“旅游”）
    private final String category;
    // 创建时间（自动记录什么时候添加的）
    private final long createTime;

    // 构造函数：添加打卡点时，用这个方法传入所有信息
    public CheckInPoint(String name, double latitude, double longitude, String category, long createTime) {
        this.name = name;
        this.latitude = latitude;
        this.longitude = longitude;
        this.category = category;
        this.createTime = createTime;
    }

    // 获取打卡点名称（后面代码要用）
    public String getName() {
        return name;
    }

    // 获取纬度（后面地图要用）
    public double getLatitude() {
        return latitude;
    }

    // 获取经度（后面地图要用）
    public double getLongitude() {
        return longitude;
    }

    // 获取分类（后面筛选要用）
    public String getCategory() {
        return category;
    }

    // 获取创建时间（后面记录要用）
    public long getCreateTime() {
        return createTime;
    }
}