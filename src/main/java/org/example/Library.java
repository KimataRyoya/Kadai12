package org.example;

import java.util.ArrayList;
import java.util.List;

public class Library {

  List<Book> bookList = new ArrayList<>();

  //書籍追加
  public void addBook(Book book) {
    bookList.add(book);
  }

  //タイトル検索
  public List<Book> searchByTitle(String title) {
    List<Book> results = new ArrayList<>();
    for (Book book : bookList) {
      if (book.getTitle().equalsIgnoreCase(title)) {
        results.add(book);
      }
    }
    return results;
  }

  //著者検索
  public List<Book> searchByAuthor(String author) {
    List<Book> results = new ArrayList<>();
    for (Book book : bookList) {
      if (book.getAuthor().equalsIgnoreCase(author)) {
        results.add(book);
      }
    }
    return results;
  }

  //番号検索
  public List<Book> searchByNumber(int number) {
    List<Book> results = new ArrayList<>();
    for (Book book : bookList) {
      if (book.getNumber() == number) { //翔哉の場合はここがStringのため異なっている
        results.add(book);
      }
    }
    return results;
  }
}

