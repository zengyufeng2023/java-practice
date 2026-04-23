package com.niit.inherit.library.Operations;

import com.niit.inherit.library.book.Book;
import com.niit.inherit.library.book.BookList;

import java.util.Scanner;

public class ReturnOperation implements IOPeration{

    @Override
    public void work(BookList bookList) {
        System.out.println("归还图书");

        System.out.println("请输入你要归还的图书的名字:");
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();


        int currentSize = bookList.getUsedSize();
        for (int i = 0; i < currentSize; i++) {
            Book book = bookList.gePos(i);
            if (name.equals(book.getName())) {
                book.setStatus(false);
                System.out.println("归还图书成功！");
                return;
            }
        }
        System.out.println("归还图书失败！");
    }
}
