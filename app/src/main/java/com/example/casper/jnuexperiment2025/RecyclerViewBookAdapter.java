package com.example.casper.jnuexperiment2025;

// 导入必要的类（Android Studio会自动导入，若报错可手动添加）
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

// 适配器类必须继承 RecyclerView.Adapter，泛型指定为自定义的ViewHolder
public class RecyclerViewBookAdapter extends RecyclerView.Adapter<RecyclerViewBookAdapter.BookViewHolder> {

    // 1. 存储要显示的图书数据（从Activity中传入）
    private final List<Book> mBookList;

    // 2. 构造方法：接收外部传入的图书列表（比如从Hello01193Activity传过来的图书数据）
    public RecyclerViewBookAdapter(List<Book> bookList) {
        mBookList = bookList; // 把外部数据保存到适配器内部
    }

    // 3. 自定义ViewHolder（核心！用于缓存列表项中的控件，提升性能）
    // ViewHolder是适配器的内部类，专门用来"暂存"每个列表项的控件（图片、文字）
    public static class BookViewHolder extends RecyclerView.ViewHolder {
        // 声明item_book.xml布局中的两个控件
        ImageView bookCover; // 图书封面的ImageView
        TextView bookName;   // 书名的TextView

        // ViewHolder的构造方法：绑定item布局中的控件
        public BookViewHolder(View itemView) {
            super(itemView);
            // 找到item_book.xml中定义的控件（通过id匹配）
            bookCover = itemView.findViewById(R.id.image_view_book_cover);
            bookName = itemView.findViewById(R.id.text_view_book_name);
        }
    }

    // 4. 创建ViewHolder（当RecyclerView需要新的列表项时调用）
    @NonNull
    @Override
    public BookViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // 加载item_book.xml布局（每个列表项的样式）
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_book, parent, false);
        // 创建ViewHolder对象，并把加载好的布局传进去
        return new BookViewHolder(view);
    }

    // 5. 绑定数据到ViewHolder（为每个列表项设置具体数据，当列表项显示时调用）
    @Override
    public void onBindViewHolder(@NonNull BookViewHolder holder, int position) {
        // 根据位置position，从图书列表中获取对应的Book对象
        Book currentBook = mBookList.get(position);

        // 把Book对象的数据设置到ViewHolder缓存的控件中
        holder.bookCover.setImageResource(currentBook.getCoverResourceId()); // 设置封面图片
        holder.bookName.setText(currentBook.getTitle()); // 设置书名
    }

    // 6. 返回列表项的总数量（告诉RecyclerView一共有多少个图书项）
    @Override
    public int getItemCount() {
        return mBookList.size(); // 数量等于图书列表的长度
    }
}