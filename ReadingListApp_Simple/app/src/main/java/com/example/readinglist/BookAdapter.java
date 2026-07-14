package com.example.readinglist;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.List;

/**
 * BookAdapter - 自定义ListView适配器
 * 继承BaseAdapter，实现数据到视图的绑定
 * 使用ViewHolder模式优化性能
 */
public class BookAdapter extends BaseAdapter {

    private Context context;
    private List<Book> bookList;
    private LayoutInflater inflater;

    public BookAdapter(Context context, List<Book> bookList) {
        this.context = context;
        this.bookList = bookList;
        this.inflater = LayoutInflater.from(context);
    }

    @Override
    public int getCount() {
        return bookList.size();
    }

    @Override
    public Book getItem(int position) {
        return bookList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return bookList.get(position).getId();
    }

    /**
     * ViewHolder内部类 - 缓存子控件引用
     */
    static class ViewHolder {
        TextView tvTitle;    // 书名
        TextView tvAuthor;   // 作者
        TextView tvStatus;   // 状态
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;

        // 判断convertView是否为空，决定是否复用
        if (convertView == null) {
            // 首次创建：加载布局
            convertView = inflater.inflate(R.layout.book_list_item, parent, false);

            // 创建ViewHolder并缓存子控件
            holder = new ViewHolder();
            holder.tvTitle = convertView.findViewById(R.id.tv_title);
            holder.tvAuthor = convertView.findViewById(R.id.tv_author);
            holder.tvStatus = convertView.findViewById(R.id.tv_status);

            // 将ViewHolder绑定到convertView
            convertView.setTag(holder);
        } else {
            // 复用已有视图
            holder = (ViewHolder) convertView.getTag();
        }

        // 获取当前位置的数据
        Book book = bookList.get(position);

        // 绑定数据到视图
        holder.tvTitle.setText(book.getTitle());
        holder.tvAuthor.setText(book.getAuthor());
        holder.tvStatus.setText(book.getStatusText());

        // 根据状态设置颜色
        if (book.getStatus() == 1) {
            holder.tvStatus.setTextColor(context.getColor(android.R.color.holo_green_dark));
        } else {
            holder.tvStatus.setTextColor(context.getColor(android.R.color.holo_red_dark));
        }

        return convertView;
    }

    /**
     * 更新数据并刷新列表
     */
    public void updateData(List<Book> newList) {
        this.bookList = newList;
        notifyDataSetChanged();
    }
}
