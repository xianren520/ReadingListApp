package com.example.readinglist;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

/**
 * MainActivity - 主界面
 * 展示书籍ListView列表，处理点击和长按事件
 */
public class MainActivity extends AppCompatActivity {

    private static final int REQUEST_ADD = 100;
    private static final int REQUEST_EDIT = 101;

    private ListView listView;
    private BookAdapter adapter;
    private BookManager bookManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 初始化数据管理器
        bookManager = new BookManager(this);

        // 初始化ListView
        listView = findViewById(R.id.list_books);
        adapter = new BookAdapter(this, bookManager.getBookList());
        listView.setAdapter(adapter);

        // 点击列表项 - 跳转编辑页面
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Book book = adapter.getItem(position);
                Intent intent = new Intent(MainActivity.this, EditBookActivity.class);
                intent.putExtra("book_id", book.getId());
                startActivityForResult(intent, REQUEST_EDIT);
            }
        });

        // 长按列表项 - 删除确认
        listView.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
                final Book book = adapter.getItem(position);
                new AlertDialog.Builder(MainActivity.this)
                        .setTitle("确认删除")
                        .setMessage("确定要删除《" + book.getTitle() + "》吗？")
                        .setPositiveButton("删除", (dialog, which) -> {
                            bookManager.deleteBook(book.getId());
                            adapter.notifyDataSetChanged();
                            Toast.makeText(MainActivity.this, "删除成功", Toast.LENGTH_SHORT).show();
                        })
                        .setNegativeButton("取消", null)
                        .show();
                return true;
            }
        });

        // 浮动按钮 - 添加书籍
        FloatingActionButton fabAdd = findViewById(R.id.fab_add);
        fabAdd.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddBookActivity.class);
            startActivityForResult(intent, REQUEST_ADD);
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK) {
            adapter.notifyDataSetChanged(); // 刷新列表
        }
    }
}
