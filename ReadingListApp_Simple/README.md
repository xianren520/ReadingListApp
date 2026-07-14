# 悦读清单 (ReadingListApp) - 简化版

## 项目简介

一款基于Android平台的书籍管理应用，以 **ListView** 为核心控件，采用自定义 **BaseAdapter** 实现。

## 功能

- ListView展示书籍列表（书名、作者、阅读状态）
- 添加书籍
- 编辑书籍（点击列表项）
- 删除书籍（长按列表项）
- 切换阅读状态（未读/已读）
- 数据本地持久化（SharedPreferences + Gson）

## 技术要点

- **自定义BaseAdapter**：继承BaseAdapter，重写getView()，使用ViewHolder模式优化
- **convertView复用**：判断convertView是否为空，为空则创建新视图，不为空则复用
- **数据持久化**：SharedPreferences + Gson JSON序列化，无需数据库

## 文件结构

```
Java源码（6个文件）：
├── Book.java              - 实体类
├── BookAdapter.java       - 自定义适配器 ⭐核心
├── BookManager.java       - 数据管理
├── MainActivity.java      - 主界面
├── AddBookActivity.java   - 添加书籍
└── EditBookActivity.java  - 编辑书籍

布局文件（4个）：
├── activity_main.xml      - 主界面
├── book_list_item.xml     - 自定义列表项 ⭐核心
├── activity_add_book.xml  - 添加页面
└── activity_edit_book.xml - 编辑页面
```

## 如何编译

1. 用Android Studio打开项目
2. 等待Gradle同步
3. Build → Build APK(s)
4. APK位置：app/build/outputs/apk/debug/app-debug.apk
