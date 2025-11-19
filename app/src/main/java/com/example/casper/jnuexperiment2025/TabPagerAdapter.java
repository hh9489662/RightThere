package com.example.casper.jnuexperiment2025;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

// 切换小助手：继承自FragmentStateAdapter
public class TabPagerAdapter extends FragmentStateAdapter {
    // 构造函数：把主Activity传进来
    public TabPagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    // 关键：每个位置返回对应的Fragment（页面）
    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0:
                return new BookListFragment(); // 第0个标签→图书页
            case 1:
                return new WebViewFragment(); // 第1个标签→搜索页
            case 2:
                return new MapFragment(); // 第2个标签→地图页
            default:
                return new BookListFragment(); // 默认返回图书页
        }
    }

    // 关键：返回标签（页面）的数量
    @Override
    public int getItemCount() {
        return 3; // 三个标签：图书、搜索、地图
    }
}