package com.example.casper.jnuexperiment2025.dataop;

import android.content.Context;
import android.util.Log;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

public class BookDataManager {
    private static final String BOOK_FILE_NAME = "books.dat";
    private static final String TAG = "BookDataManager";

    public static void saveBooks(List<Book> bookList, Context context) {
        try {
            FileOutputStream fos = context.openFileOutput(BOOK_FILE_NAME, Context.MODE_PRIVATE);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(bookList);
            oos.close();
            fos.close();
            Log.d(TAG, "图书存好了~");
        } catch (Exception e) {
            Log.e(TAG, "存图书出错了：" + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public static List<Book> loadBooks(Context context) {
        List<Book> bookList = new ArrayList<>();
        try {
            FileInputStream fis = context.openFileInput(BOOK_FILE_NAME);
            ObjectInputStream ois = new ObjectInputStream(fis);
            bookList = (List<Book>) ois.readObject();
            ois.close();
            fis.close();
            Log.d(TAG, "读了" + bookList.size() + "本图书~");
        } catch (Exception e) {
            Log.d(TAG, "没找到旧图书，新建一个空的~");
        }
        return bookList;
    }
}