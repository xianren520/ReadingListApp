package com.example.readinglist;

import java.io.Serializable;

/**
 * Book实体类 - 书籍数据对象
 */
public class Book implements Serializable {

    private int id;             // 唯一标识
    private String title;       // 书名
    private String author;      // 作者
    private int status;         // 0=未读, 1=已读

    public Book() {}

    public Book(int id, String title, String author, int status) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.status = status;
    }

    // Getter和Setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public int getStatus() { return status; }
    public void setStatus(int status) { this.status = status; }

    public String getStatusText() {
        return status == 1 ? "已读" : "未读";
    }
}
