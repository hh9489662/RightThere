package com.example.casper.jnuexperiment2025;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.casper.jnuexperiment2025.dataop.Book;
import com.example.casper.jnuexperiment2025.dataop.BookDataManager;

import java.util.ArrayList;
import java.util.List;

public class Hello01193Activity extends AppCompatActivity {
    private RecyclerView mRecyclerView;
    private RecyclerViewBookAdapter mAdapter;
    private List<Book> mBookList;
    private int mCurrentLongClickPos = -1;

    private final ActivityResultLauncher<Intent> detailsLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            new ActivityResultCallback<ActivityResult>() {
                @Override
                public void onActivityResult(ActivityResult result) {
                    if (result.getResultCode() == RESULT_OK) {
                        Intent data = result.getData();
                        if (data != null) {
                            String title = data.getStringExtra(BookDetailsActivity.KEY_TITLE);
                            double price = data.getDoubleExtra(BookDetailsActivity.KEY_PRICE, 0.0);
                            int position = data.getIntExtra(BookDetailsActivity.KEY_POSITION, -1);

                            if (position == -1) {
                                int insertPos = (mCurrentLongClickPos >= 0) ? mCurrentLongClickPos + 1 : 0;
                                mBookList.add(insertPos, new Book(title, price, R.drawable.book_no_name));
                                mAdapter.notifyItemInserted(insertPos);
                                Toast.makeText(Hello01193Activity.this, "新增图书成功", Toast.LENGTH_SHORT).show();
                            } else {
                                mBookList.set(position, new Book(title, price, R.drawable.book_no_name));
                                mAdapter.notifyItemChanged(position);
                                Toast.makeText(Hello01193Activity.this, "修改图书成功", Toast.LENGTH_SHORT).show();
                            }

                            BookDataManager.saveBooks(mBookList, Hello01193Activity.this);
                        }
                    }
                }
            }
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hello01193);

        mBookList = BookDataManager.loadBooks(this);
        if (mBookList.isEmpty()) {
            mBookList = getInitialBookList();
            BookDataManager.saveBooks(mBookList, this);
        }

        mRecyclerView = findViewById(R.id.recycler_view_my_books);
        mRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        mAdapter = new RecyclerViewBookAdapter(mBookList);
        mRecyclerView.setAdapter(mAdapter);

        mAdapter.setOnItemLongClickListener(position -> {
            mCurrentLongClickPos = position;
        });

        registerForContextMenu(mRecyclerView);
    }

    private List<Book> getInitialBookList() {
        List<Book> books = new ArrayList<>();
        books.add(new Book("无名之书", 19.9, R.drawable.book_no_name));
        books.add(new Book("软件项目管理案例教程（第3版）", 49.9, R.drawable.book_2));
        books.add(new Book("信息安全数学基础（第2版）", 59.9, R.drawable.book_1));
        return books;
    }

    @Override
    public boolean onContextItemSelected(MenuItem item) {
        int menuId = item.getItemId();

        if (menuId == R.id.menu_update || menuId == R.id.menu_delete) {
            if (mCurrentLongClickPos < 0 || mCurrentLongClickPos >= mBookList.size()) {
                Toast.makeText(this, "未选中有效图书", Toast.LENGTH_SHORT).show();
                return true;
            }
        }

        if (menuId == R.id.menu_add) {
            Intent intent = new Intent(this, BookDetailsActivity.class);
            intent.putExtra(BookDetailsActivity.KEY_POSITION, -1);
            detailsLauncher.launch(intent);
            return true;
        } else if (menuId == R.id.menu_update) {
            Book currentBook = mBookList.get(mCurrentLongClickPos);
            Intent intent = new Intent(this, BookDetailsActivity.class);
            intent.putExtra(BookDetailsActivity.KEY_TITLE, currentBook.getTitle());
            intent.putExtra(BookDetailsActivity.KEY_PRICE, currentBook.getPrice());
            intent.putExtra(BookDetailsActivity.KEY_POSITION, mCurrentLongClickPos);
            detailsLauncher.launch(intent);
            return true;
        } else if (menuId == R.id.menu_delete) {
            Book currentBook = mBookList.get(mCurrentLongClickPos);
            new AlertDialog.Builder(this)
                    .setTitle("确认删除")
                    .setMessage("是否删除《" + currentBook.getTitle() + "》？")
                    .setPositiveButton("是", (dialog, which) -> {
                        mBookList.remove(mCurrentLongClickPos);
                        mAdapter.notifyItemRemoved(mCurrentLongClickPos);
                        mCurrentLongClickPos = -1;
                        Toast.makeText(this, "删除图书成功", Toast.LENGTH_SHORT).show();

                        BookDataManager.saveBooks(mBookList, Hello01193Activity.this);
                    })
                    .setNegativeButton("否", null)
                    .show();
            return true;
        }

        return super.onContextItemSelected(item);
    }
}