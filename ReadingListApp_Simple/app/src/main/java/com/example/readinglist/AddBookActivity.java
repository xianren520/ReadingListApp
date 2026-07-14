package com.example.readinglist;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

/**
 * AddBookActivity - 添加书籍页面
 */
public class AddBookActivity extends AppCompatActivity {

    private EditText etTitle, etAuthor;
    private RadioGroup rgStatus;
    private Button btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_book);

        // 显示返回按钮
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("添加书籍");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // 初始化控件
        etTitle = findViewById(R.id.et_title);
        etAuthor = findViewById(R.id.et_author);
        rgStatus = findViewById(R.id.rg_status);
        btnSave = findViewById(R.id.btn_save);

        // 保存按钮
        btnSave.setOnClickListener(v -> saveBook());
    }

    /**
     * 保存书籍
     */
    private void saveBook() {
        String title = etTitle.getText().toString().trim();
        String author = etAuthor.getText().toString().trim();

        // 简单验证
        if (title.isEmpty()) {
            Toast.makeText(this, "书名不能为空", Toast.LENGTH_SHORT).show();
            return;
        }
        if (author.isEmpty()) {
            Toast.makeText(this, "作者不能为空", Toast.LENGTH_SHORT).show();
            return;
        }

        // 获取状态
        int status = 0;
        if (rgStatus.getCheckedRadioButtonId() == R.id.rb_read) {
            status = 1;
        }

        // 创建并保存
        Book book = new Book();
        book.setTitle(title);
        book.setAuthor(author);
        book.setStatus(status);

        new BookManager(this).addBook(book);

        Toast.makeText(this, "添加成功", Toast.LENGTH_SHORT).show();
        setResult(RESULT_OK);
        finish();
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
