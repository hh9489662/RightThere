package com.example.casper.jnuexperiment2025;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.casper.jnuexperiment2025.dataop.Book;
import com.example.casper.jnuexperiment2025.dataop.BookDataManager;

import java.util.ArrayList;
import java.util.List;

public class BookListFragment extends Fragment {
    private RecyclerView mRecyclerView;
    private RecyclerViewBookAdapter mAdapter;
    private List<Book> mBookList;

    // 修复错误：显式指定泛型为ActivityResult
    private final ActivityResultLauncher<Intent> detailsLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            new ActivityResultCallback<ActivityResult>() {
                @Override
                public void onActivityResult(ActivityResult result) {
                    // 消除警告：用FragmentActivity.RESULT_OK
                    if (result.getResultCode() == FragmentActivity.RESULT_OK) {
                        Intent data = result.getData();
                        if (data != null) {
                            String title = data.getStringExtra(BookDetailsActivity.KEY_TITLE);
                            double price = data.getDoubleExtra(BookDetailsActivity.KEY_PRICE, 0.0);
                            int position = data.getIntExtra(BookDetailsActivity.KEY_POSITION, -1);

                            if (position == -1) {
                                int insertPos = (mCurrentLongClickPos[0] >= 0) ? mCurrentLongClickPos[0] + 1 : 0;
                                mBookList.add(insertPos, new Book(title, price, R.drawable.book_no_name));
                                mAdapter.notifyItemInserted(insertPos);
                                Toast.makeText(getActivity(), "新增图书成功", Toast.LENGTH_SHORT).show();
                            } else {
                                mBookList.set(position, new Book(title, price, R.drawable.book_no_name));
                                mAdapter.notifyItemChanged(position);
                                Toast.makeText(getActivity(), "修改图书成功", Toast.LENGTH_SHORT).show();
                            }

                            BookDataManager.saveBooks(mBookList, getActivity());
                        }
                    }
                }
            }
    );

    // 用数组存长按位置（消除局部变量警告）
    private final int[] mCurrentLongClickPos = {-1};

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.activity_hello01193, container, false);

        mBookList = BookDataManager.loadBooks(getActivity());
        if (mBookList.isEmpty()) {
            mBookList = getInitialBookList();
            BookDataManager.saveBooks(mBookList, getActivity());
        }

        mRecyclerView = view.findViewById(R.id.recycler_view_my_books);
        mRecyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        mAdapter = new RecyclerViewBookAdapter(mBookList);
        mRecyclerView.setAdapter(mAdapter);

        // 简化lambda（消除警告）
        mAdapter.setOnItemLongClickListener(position -> mCurrentLongClickPos[0] = position);

        registerForContextMenu(mRecyclerView);
        return view;
    }

    private List<Book> getInitialBookList() {
        List<Book> books = new ArrayList<>();
        books.add(new Book("无名之书", 19.9, R.drawable.book_no_name));
        books.add(new Book("软件项目管理案例教程（第3版）", 49.9, R.drawable.book_2));
        books.add(new Book("信息安全数学基础（第2版）", 59.9, R.drawable.book_1));
        return books;
    }

    @Override
    public boolean onContextItemSelected(android.view.MenuItem item) {
        int menuId = item.getItemId();

        if (menuId == R.id.menu_update || menuId == R.id.menu_delete) {
            if (mCurrentLongClickPos[0] < 0 || mCurrentLongClickPos[0] >= mBookList.size()) {
                Toast.makeText(getActivity(), "未选中有效图书", Toast.LENGTH_SHORT).show();
                return true;
            }
        }

        if (menuId == R.id.menu_add) {
            Intent intent = new Intent(getActivity(), BookDetailsActivity.class);
            intent.putExtra(BookDetailsActivity.KEY_POSITION, -1);
            detailsLauncher.launch(intent);
            return true;
        } else if (menuId == R.id.menu_update) {
            Book currentBook = mBookList.get(mCurrentLongClickPos[0]);
            Intent intent = new Intent(getActivity(), BookDetailsActivity.class);
            intent.putExtra(BookDetailsActivity.KEY_TITLE, currentBook.getTitle());
            intent.putExtra(BookDetailsActivity.KEY_PRICE, currentBook.getPrice());
            intent.putExtra(BookDetailsActivity.KEY_POSITION, mCurrentLongClickPos[0]);
            detailsLauncher.launch(intent);
            return true;
        } else if (menuId == R.id.menu_delete) {
            Book currentBook = mBookList.get(mCurrentLongClickPos[0]);
            new AlertDialog.Builder(getActivity())
                    .setTitle("确认删除")
                    .setMessage("是否删除《" + currentBook.getTitle() + "》？")
                    .setPositiveButton("是", (dialog, which) -> {
                        mBookList.remove(mCurrentLongClickPos[0]);
                        mAdapter.notifyItemRemoved(mCurrentLongClickPos[0]);
                        mCurrentLongClickPos[0] = -1;
                        Toast.makeText(getActivity(), "删除图书成功", Toast.LENGTH_SHORT).show();
                        BookDataManager.saveBooks(mBookList, getActivity());
                    })
                    .setNegativeButton("否", null)
                    .show();
            return true;
        }

        return super.onContextItemSelected(item);
    }
}