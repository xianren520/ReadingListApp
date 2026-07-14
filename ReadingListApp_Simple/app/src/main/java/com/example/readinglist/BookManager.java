package com.example.readinglist;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

/**
 * BookManager - 书籍数据管理类
 * 使用SharedPreferences + Gson实现数据持久化
 */
public class BookManager {

    private static final String PREF_NAME = "book_data";
    private static final String KEY_BOOKS = "books_json";

    private SharedPreferences prefs;
    private Gson gson;
    private List<Book> bookList;

    public BookManager(Context context) {
        prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        gson = new Gson();
        loadBooks();
    }

    /**
     * 从SharedPreferences加载数据
     */
    private void loadBooks() {
        String json = prefs.getString(KEY_BOOKS, null);
        if (json != null) {
            Type type = new TypeToken<ArrayList<Book>>(){}.getType();
            bookList = gson.fromJson(json, type);
        } else {
            // 首次使用，创建示例数据
            bookList = new ArrayList<>();
            bookList.add(new Book(1, "红楼梦", "曹雪芹", 1));
            bookList.add(new Book(2, "西游记", "吴承恩", 0));
            bookList.add(new Book(3, "三国演义", "罗贯中", 0));
            bookList.add(new Book(4, "水浒传", "施耐庵", 1));
            saveBooks();
        }
    }

    /**
     * 保存数据到SharedPreferences
     */
    private void saveBooks() {
        String json = gson.toJson(bookList);
        prefs.edit().putString(KEY_BOOKS, json).apply();
    }

    /**
     * 获取所有书籍
     */
    public List<Book> getBookList() {
        return bookList;
    }

    /**
     * 添加书籍
     */
    public void addBook(Book book) {
        int newId = 1;
        for (Book b : bookList) {
            if (b.getId() >= newId) newId = b.getId() + 1;
        }
        book.setId(newId);
        bookList.add(book);
        saveBooks();
    }

    /**
     * 更新书籍
     */
    public void updateBook(Book book) {
        for (int i = 0; i < bookList.size(); i++) {
            if (bookList.get(i).getId() == book.getId()) {
                bookList.set(i, book);
                break;
            }
        }
        saveBooks();
    }

    /**
     * 删除书籍
     */
    public void deleteBook(int id) {
        for (int i = bookList.size() - 1; i >= 0; i--) {
            if (bookList.get(i).getId() == id) {
                bookList.remove(i);
                break;
            }
        }
        saveBooks();
    }

    /**
     * 根据ID查询书籍
     */
    public Book getBookById(int id) {
        for (Book book : bookList) {
            if (book.getId() == id) return book;
        }
        return null;
    }
}
