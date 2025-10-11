package com.example.casper.jnuexperiment2025;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Hello01193Activity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_hello01193);
        TextView tv = findViewById(R.id.textview_hello_zhuhai);
        // 2. 修改文本为hello_jnu（引用字符串资源）
        tv.setText(R.string.hello_jnu);

        // 步骤5：动态添加Button
        // 1. 获取根布局（这里用你的根布局id：main）
        ConstraintLayout mainLayout = findViewById(R.id.main);  // 注意这里改了id

        // 2. 创建Button
        Button clickButton = new Button(this);
        clickButton.setText("Click it");  // 按钮文本
        clickButton.setId(View.generateViewId());  // 生成唯一id（必须）

        // 3. 设置Button宽高参数
        ConstraintLayout.LayoutParams params = new ConstraintLayout.LayoutParams(
                ConstraintLayout.LayoutParams.WRAP_CONTENT,
                ConstraintLayout.LayoutParams.WRAP_CONTENT
        );
        clickButton.setLayoutParams(params);

        // 4. 添加Button到根布局
        mainLayout.addView(clickButton);

        // 5. 设置Button的位置约束（水平居中，垂直在TextView下方与底部之间）
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(mainLayout);  // 复制当前布局约束

        // 水平居中：左右对齐根布局
        constraintSet.connect(clickButton.getId(), ConstraintSet.LEFT, mainLayout.getId(), ConstraintSet.LEFT);
        constraintSet.connect(clickButton.getId(), ConstraintSet.RIGHT, mainLayout.getId(), ConstraintSet.RIGHT);

        // 垂直位置：顶部对齐TextView底部，底部对齐根布局底部，垂直居中（bias=0.5）
        constraintSet.connect(clickButton.getId(), ConstraintSet.TOP, tv.getId(), ConstraintSet.BOTTOM);
        constraintSet.connect(clickButton.getId(), ConstraintSet.BOTTOM, mainLayout.getId(), ConstraintSet.BOTTOM);
        constraintSet.setVerticalBias(clickButton.getId(), 0.5f);  // 垂直方向居中分布

        // 应用约束
        constraintSet.applyTo(mainLayout);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}