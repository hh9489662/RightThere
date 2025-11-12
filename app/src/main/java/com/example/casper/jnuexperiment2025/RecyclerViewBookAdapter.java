package com.example.casper.jnuexperiment2025;

import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.casper.jnuexperiment2025.dataop.Book;

import java.util.List;
import java.util.Locale;

public class RecyclerViewBookAdapter extends RecyclerView.Adapter<RecyclerViewBookAdapter.BookViewHolder> {
    private final List<Book> mBookList;
    private OnItemLongClickListener mOnItemLongClickListener;

    public interface OnItemLongClickListener {
        void onItemLongClick(int position);
    }

    public void setOnItemLongClickListener(OnItemLongClickListener listener) {
        this.mOnItemLongClickListener = listener;
    }

    public RecyclerViewBookAdapter(List<Book> bookList) {
        this.mBookList = bookList;
    }

    public static class BookViewHolder extends RecyclerView.ViewHolder implements View.OnCreateContextMenuListener {
        ImageView bookCover;
        TextView bookName;
        TextView bookPrice;

        public BookViewHolder(@NonNull View itemView) {
            super(itemView);
            bookCover = itemView.findViewById(R.id.image_view_book_cover);
            bookName = itemView.findViewById(R.id.text_view_book_name);
            bookPrice = itemView.findViewById(R.id.text_view_book_price);
            itemView.setOnCreateContextMenuListener(this);
        }

        @Override
        public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
            menu.add(0, R.id.menu_add, 0, "增加");
            menu.add(0, R.id.menu_update, 1, "更新");
            menu.add(0, R.id.menu_delete, 2, "删除");
        }
    }

    @NonNull
    @Override
    public BookViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_book, parent, false);
        return new BookViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull BookViewHolder holder, int position) {
        Book currentBook = mBookList.get(position);
        holder.bookCover.setImageResource(currentBook.getCoverResourceId());
        holder.bookName.setText(currentBook.getTitle());
        holder.bookPrice.setText(String.format(Locale.getDefault(), "¥%.2f", currentBook.getPrice()));

        holder.itemView.setOnLongClickListener(v -> {
            if (mOnItemLongClickListener != null) {
                mOnItemLongClickListener.onItemLongClick(position);
            }
            v.showContextMenu();
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return mBookList.size();
    }
}