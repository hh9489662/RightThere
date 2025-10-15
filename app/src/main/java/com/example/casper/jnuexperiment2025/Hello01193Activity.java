package com.example.casper.jnuexperiment2025;



import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

public class Hello01193Activity extends AppCompatActivity {

    // 成员变量：保存用户点击的数字，初始为空
    private String clickedNumber = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // 加载布局文件（和上面的布局对应）
        setContentView(R.layout.activity_hello01193);

        // ========== 1. 绑定10个数字按钮 ==========
        bindNumberButton(R.id.buttonview_number_0, "0");
        bindNumberButton(R.id.buttonview_number_1, "1");
        bindNumberButton(R.id.buttonview_number_2, "2");
        bindNumberButton(R.id.buttonview_number_3, "3");
        bindNumberButton(R.id.buttonview_number_4, "4");
        bindNumberButton(R.id.buttonview_number_5, "5");
        bindNumberButton(R.id.buttonview_number_6, "6");
        bindNumberButton(R.id.buttonview_number_7, "7");
        bindNumberButton(R.id.buttonview_number_8, "8");
        bindNumberButton(R.id.buttonview_number_9, "9");

        // ========== 2. 绑定Remove按钮（弹窗确认清除） ==========
        Button removeButton = findViewById(R.id.buttonview_remove);
        removeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 弹出AlertDialog
                new AlertDialog.Builder(Hello01193Activity.this)
                        .setTitle(R.string.dialog_title)  // 标题用资源
                        .setMessage(R.string.dialog_message)  // 内容用资源
                        .setPositiveButton(R.string.dialog_confirm, (dialog, which) -> {
                            // 点击“OK”：清空数字
                            clickedNumber = "";
                        })
                        .setNegativeButton(R.string.dialog_cancel, null)  // 点击“Cancel”：不操作
                        .show();  // 显示弹窗
            }
        });

        // ========== 3. 绑定Input按钮（Toast显示结果） ==========
        Button inputButton = findViewById(R.id.buttonview_input);
        inputButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 替换Toast文本的占位符 %s 为 clickedNumber
                String toastText = getString(R.string.toast_input, clickedNumber);
                Toast.makeText(Hello01193Activity.this, toastText, Toast.LENGTH_SHORT).show();
            }
        });
    }

    // 封装：给数字按钮设置点击事件（避免重复写代码）
    private void bindNumberButton(int buttonId, String number) {
        Button button = findViewById(buttonId);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 点击时，把数字拼接到 clickedNumber 里
                clickedNumber += number;
            }
        });
    }
}