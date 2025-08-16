package org.example;

public class Book {

  String title;

  String author;

  int number;

  // コンストラクタ
  public Book(String title, String author, int number) {
    this.title = title;
    this.author = author;
    this.number = number;
  }

  //getterメソッド
  public String getTitle() {
    return title;
  }

  public String getAuthor() {
    return author;
  }

  public int getNumber() {
    return number;
  }

  @Override
  public String toString() {
    return "タイトル：" + title + ",著者：" + author + ",番号：" + number;
  }
}
