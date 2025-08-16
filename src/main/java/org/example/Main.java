package org.example;

import java.util.List;

public class Main {

  public static void main(String[] args) {

    Library library = new Library();

    library.addBook(new Book("BLEACH", "久保帯人", 1));
    library.addBook(new Book("ゾンビパウダー", "久保帯人", 2));
    library.addBook(new Book("ワンピース", "尾田栄一郎", 3));

    //タイトル検索
    System.out.println("タイトル検索：BLEACH");
    List<Book> titleResults = library.searchByTitle("BLEACH");
    for (Book book : titleResults) {
      System.out.println(book);
    }

    System.out.println("著者検索：久保帯人");
    List<Book> authorResults = library.searchByAuthor("久保帯人");
    for (Book book : authorResults) {
      System.out.println(book);
    }

    System.out.println("番号検索：3");
    List<Book> numberResults = library.searchByNumber(3);
    for (Book book : numberResults) {
      System.out.println(book);
    }
  }
}

//　図書管理システムをつくる
//　書籍(Book)を管理する情報（書籍、著者、番号）を持つオブジェクト（クラス）を作ってそこに情報を格納してください
//　図書館（Libraryクラス）を作って、そこにBookをListに持つようなものを保持する
//　mainメソッドからこのLibraryクラスに対して検索ができるようにする。
//　Libraryクラスは書籍検索の機能をもつ
//　タイトル検索、著者検索、番号検索メソッドをLibraryに持たせる
//　それをmainメソッドから実行して、実行結果をコンソールに出力する


