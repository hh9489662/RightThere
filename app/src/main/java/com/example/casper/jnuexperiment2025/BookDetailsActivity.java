package com.example.casper.jnuexperiment2025;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.casper.jnuexperiment2025.dataop.Book;

public class BookDetailsActivity extends AppCompatActivity {
    public static final String KEY_TITLE = "book_title";
    public static final String KEY_PRICE = "book_price";
    public static final String KEY_POSITION = "book_position";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book_details);

        EditText etTitle = findViewById(R.id.et_book_title);
        EditText etPrice = findViewById(R.id.et_book_price);
        Button btnConfirm = findViewById(R.id.btn_confirm);

        Intent intent = getIntent();
        String originalTitle = intent.getStringExtra(KEY_TITLE);
        double originalPrice = intent.getDoubleExtra(KEY_PRICE, 0.0);
        int position = intent.getIntExtra(KEY_POSITION, -1);

        if (position != -1) {
            etTitle.setText(originalTitle);
            etPrice.setText(String.valueOf(originalPrice));
        }

        btnConfirm.setOnClickListener(v -> {
            String title = etTitle.getText().toString().trim();
            String priceStr = etPrice.getText().toString().trim();

            if (title.isEmpty()) {
                Toast.makeText(this, "请输入书名", Toast.LENGTH_SHORT).show();
                return;
            }
            if (priceStr.isEmpty()) {
                Toast.makeText(this, "请输入价格", Toast.LENGTH_SHORT).show();
                return;
            }
            double price;
            try {
                price = Double.parseDouble(priceStr);
            } catch (NumberFormatException e) {
                Toast.makeText(this, "价格格式错啦", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent resultIntent = new Intent();
            resultIntent.putExtra(KEY_TITLE, title);
            resultIntent.putExtra(KEY_PRICE, price);
            resultIntent.putExtra(KEY_POSITION, position);

            setResult(RESULT_OK, resultIntent);
            finish();
        });
    }
}