package org.example;

import java.util.List;

public class Main {

  public static void main(String[] args) {

    Book book1 = new Book("BLEACH", "久保帯人", 1);
    Book book2 = new Book("ゾンビパウダー", "久保帯人", 2);
    Book book3 = new Book("ワンピース", "尾田栄一郎", 3);

    List<Book> bookList = List.of(book1, book2, book3);
  }
}

//　図書管理システムをつくる
//　書籍(Book)を管理する情報（書籍、著者、番号）を持つオブジェクト（クラス）を作ってそこに情報を格納してください
//　図書館（Libraryクラス）を作って、そこにBookをListに持つようなものを保持する
//　mainメソッドからこのLibraryクラスに対して検索ができるようにする。
//　Libraryクラスは書籍検索の機能をもつ
//　タイトル検索、著者検索、番号検索メソッドをLibraryに持たせる
//　それをmainメソッドから実行して、実行結果をコンソールに出力する


