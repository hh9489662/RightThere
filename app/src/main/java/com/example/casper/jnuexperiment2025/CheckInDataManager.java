package com.example.casper.jnuexperiment2025;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.List;
import java.lang.reflect.Type;

// 打卡点存储工具：保存/获取打卡点数据（复用图书存储的逻辑）
public class CheckInDataManager {
    // 存储数据的“钥匙”（和图书的区分开，避免混乱）
    private static final String KEY_CHECK_IN_POINTS = "check_in_points";
    // 存储数据的工具（和图书存储用的是同一个，只是钥匙不同）
    private final SharedPreferences sp;
    // 解析数据的工具（和图书存储复用）
    private final Gson gson;

    // 构造函数：初始化存储工具（不用改，直接复用）
    public CheckInDataManager(Context context) {
        sp = context.getSharedPreferences("app_data", Context.MODE_PRIVATE);
        gson = new Gson();
    }

    // 保存打卡点列表（把打卡点存到手机里）
    public void saveCheckInPoints(List<CheckInPoint> points) {
        // 把打卡点列表转换成字符串，方便存储
        String json = gson.toJson(points);
        // 用上面的“钥匙”把数据存起来
        sp.edit().putString(KEY_CHECK_IN_POINTS, json).apply();
    }

    // 获取所有打卡点（从手机里读出之前存的打卡点）
    public List<CheckInPoint> getCheckInPoints() {
        // 用“钥匙”读出存储的字符串
        String json = sp.getString(KEY_CHECK_IN_POINTS, "[]");
        // 把字符串转换成打卡点列表
        Type type = new TypeToken<List<CheckInPoint>>() {}.getType();
        return gson.fromJson(json, type);
    }
}