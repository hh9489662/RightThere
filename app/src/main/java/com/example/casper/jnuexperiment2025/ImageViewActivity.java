package com.example.casper.jnuexperiment2025;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.ImageView;

public class ImageViewActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_image_view); // 对应布局文件

        // 关键修改：将 R.id.image_view 改为 R.id.image_view_funny（与布局ID一致）
        ImageView imageView = findViewById(R.id.image_view_funny);
        if (getIntent().hasExtra("image_res_id")) {
            int resId = getIntent().getIntExtra("image_res_id", R.drawable.book_no_name);
            imageView.setImageResource(resId);
        }
    }
}