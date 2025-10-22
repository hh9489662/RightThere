package com.example.casper.jnuexperiment2025;



import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ImageViewActivity extends AppCompatActivity {
    // 1. 只声明控件，不初始化
    private Button buttonPrevious, buttonNext;
    private ImageView imageViewFunny;
    // 图片资源数组（对应drawable中的图片）
    private int[] imageIDArray = {
            R.drawable.funny_1,
            R.drawable.funny_2,
            R.drawable.funny_3,
            R.drawable.funny_4,
            R.drawable.funny_5,
            R.drawable.funny_6
    };
    private int imageIDArrayCurrentIndex; // 当前图片索引

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        // 加载布局（必须先加载布局，才能findViewById）
        setContentView(R.layout.activity_image_view);

        // 2. 初始化当前索引（替代错误的构造函数）
        imageIDArrayCurrentIndex = 0;

        // 3. 初始化控件（布局加载后才能调用findViewById）
        buttonPrevious = findViewById(R.id.button_previous);
        buttonNext = findViewById(R.id.button_next);
        imageViewFunny = findViewById(R.id.image_view_funny);

        // 4. 设置按钮点击监听器
        buttonPrevious.setOnClickListener(new MyButtonClickListener());
        buttonNext.setOnClickListener(new MyButtonClickListener());

        // 窗口适配代码（保留，不影响功能）
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 初始化显示第一张图片
        imageViewFunny.setImageResource(imageIDArray[imageIDArrayCurrentIndex]);
    }

    // 按钮点击监听器
    private class MyButtonClickListener implements View.OnClickListener {
        @Override
        public void onClick(View view) {
            // 用ID判断点击的是哪个按钮（更可靠）
            if (view.getId() == R.id.button_next) {
                // 下一张：索引+1，越界则回到0
                imageIDArrayCurrentIndex++;
                if (imageIDArrayCurrentIndex >= imageIDArray.length) {
                    imageIDArrayCurrentIndex = 0;
                }
            } else if (view.getId() == R.id.button_previous) {
                // 上一张：索引-1，越界则回到最后一张
                imageIDArrayCurrentIndex--;
                if (imageIDArrayCurrentIndex < 0) {
                    imageIDArrayCurrentIndex = imageIDArray.length - 1;
                }
            }
            // 显示当前索引对应的图片
            imageViewFunny.setImageResource(imageIDArray[imageIDArrayCurrentIndex]);
            // 打印日志（方便调试，可选）
            Log.d("ImageViewActivity", "当前图片索引：" + imageIDArrayCurrentIndex);
        }
    }
}