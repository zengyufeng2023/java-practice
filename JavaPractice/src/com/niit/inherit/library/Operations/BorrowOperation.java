package com.niit.inherit.library.Operations;

import com.niit.inherit.library.book.Book;
import com.niit.inherit.library.book.BookList;

import java.util.Scanner;

public class BorrowOperation implements  IOPeration {

    @Override
    public void work(BookList bookList) {
        System.out.println("借阅图书");

        System.out.println("请输入你要借阅的图书的名字:");
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();


        int currentSize = bookList.getUsedSize();
        for (int i = 0; i < currentSize; i++) {
            Book book = bookList.gePos(i);
            if (name.equals(book.getName())) {
                book.setStatus(true);
                System.out.println("借阅图书成功！");
                return;
            }
        }
        System.out.println("没有你要借阅的图书！");
    }
}
