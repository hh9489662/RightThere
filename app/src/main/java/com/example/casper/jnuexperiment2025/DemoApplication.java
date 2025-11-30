package com.example.casper.jnuexperiment2025;

import android.app.Application;

// 只保留基础的Application继承，不导入任何腾讯地图类
public class DemoApplication extends Application {
    // 空实现onCreate，不需要额外初始化（4.3.4版本SDK会自动初始化）
    @Override
    public void onCreate() {
        super.onCreate();
    }
}