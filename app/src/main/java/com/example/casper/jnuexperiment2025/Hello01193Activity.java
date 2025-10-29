package com.example.casper.jnuexperiment2025; // 这行必须加，且和你的项目包名一致

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;


public class Hello01193Activity extends AppCompatActivity {



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // 加载布局（对应activity_hello01193.xml）
        setContentView(R.layout.activity_hello01193);


        // 改为局部变量
        RecyclerView mRecyclerView = findViewById(R.id.recycler_view_my_books);
        mRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        List<Book> bookList = getListBooks();
        // 改为局部变量
        RecyclerViewBookAdapter mAdapter = new RecyclerViewBookAdapter(bookList);
        mRecyclerView.setAdapter(mAdapter);
    }

    // 提供图书数据的方法：返回List<Book>
    private List<Book> getListBooks() {
        List<Book> books = new ArrayList<>();
        // 添加实验要求的三本书（资源ID对应drawable中的图片）
        books.add(new Book("无名之书", R.drawable.book_no_name));
        books.add(new Book("软件项目管理案例教程（第3版）", R.drawable.book_2));
        books.add(new Book("信息安全数学基础（第2版）", R.drawable.book_1));
        return books;
    }
}