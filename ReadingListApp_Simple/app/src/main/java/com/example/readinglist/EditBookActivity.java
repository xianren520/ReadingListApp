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
 * EditBookActivity - 编辑书籍页面
 */
public class EditBookActivity extends AppCompatActivity {

    private EditText etTitle, etAuthor;
    private RadioGroup rgStatus;
    private Button btnSave, btnCancel;

    private BookManager bookManager;
    private Book book;
    private int bookId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_book);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("编辑书籍");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // 获取书籍ID
        bookId = getIntent().getIntExtra("book_id", -1);
        if (bookId == -1) {
            Toast.makeText(this, "书籍ID无效", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        bookManager = new BookManager(this);
        book = bookManager.getBookById(bookId);
        if (book == null) {
            Toast.makeText(this, "书籍不存在", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // 初始化控件
        etTitle = findViewById(R.id.et_title);
        etAuthor = findViewById(R.id.et_author);
        rgStatus = findViewById(R.id.rg_status);
        btnSave = findViewById(R.id.btn_save);
        btnCancel = findViewById(R.id.btn_cancel);

        // 填充数据
        etTitle.setText(book.getTitle());
        etAuthor.setText(book.getAuthor());
        if (book.getStatus() == 1) {
            rgStatus.check(R.id.rb_read);
        } else {
            rgStatus.check(R.id.rb_unread);
        }

        // 按钮事件
        btnSave.setOnClickListener(v -> updateBook());
        btnCancel.setOnClickListener(v -> finish());
    }

    /**
     * 更新书籍
     */
    private void updateBook() {
        String title = etTitle.getText().toString().trim();
        String author = etAuthor.getText().toString().trim();

        if (title.isEmpty()) {
            Toast.makeText(this, "书名不能为空", Toast.LENGTH_SHORT).show();
            return;
        }
        if (author.isEmpty()) {
            Toast.makeText(this, "作者不能为空", Toast.LENGTH_SHORT).show();
            return;
        }

        int status = 0;
        if (rgStatus.getCheckedRadioButtonId() == R.id.rb_read) {
            status = 1;
        }

        book.setTitle(title);
        book.setAuthor(author);
        book.setStatus(status);

        bookManager.updateBook(book);

        Toast.makeText(this, "保存成功", Toast.LENGTH_SHORT).show();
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
