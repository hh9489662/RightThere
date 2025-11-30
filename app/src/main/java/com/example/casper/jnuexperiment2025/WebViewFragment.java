package com.example.casper.jnuexperiment2025;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public class WebViewFragment extends Fragment {

    public WebViewFragment() {
        super();
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.fragment_web_view, container, false);
        WebView webView = rootView.findViewById(R.id.webview);

        // 1. 配置WebView的基础设置
        WebSettings webSettings = webView.getSettings();
        webSettings.setJavaScriptEnabled(true); // 允许加载JS（百度需要）
        webSettings.setLoadWithOverviewMode(true); // 自适应屏幕
        webSettings.setUseWideViewPort(true); // 支持宽屏

        // 2. 设置WebViewClient，确保网页在WebView内打开（不跳浏览器）
        webView.setWebViewClient(new WebViewClient());

        // 3. 加载正确的百度首页链接（必须是https开头的标准链接）
        webView.loadUrl("https://www.baidu.com");

        return rootView;
    }
}