package com.niit.inherit.library.Operations;

import com.niit.inherit.library.book.Book;
import com.niit.inherit.library.book.BookList;

import java.util.Scanner;

public class AddOperation implements IOPeration {

    @Override
    public void work(BookList bookList) {
        System.out.println("添加图书");
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入你要新增图书的名字：");
        String name = sc.nextLine();
        System.out.println("请输入你要新增图书的作者：");
        String autor = sc.nextLine();
        System.out.println("请输入你要新增图书的价格：");
        int price = sc.nextInt();
        sc.nextLine();
        System.out.println("请输入你要新增图书的类型：");
        String type = sc.nextLine();

        Book book = new Book(name, autor, price, type);
//        1.获取当前可以存放书位置
        int currentSize= bookList.getUsedSize();
//        2.把书放入指定位置
        bookList.setBooks(book,currentSize);
//        3.书的有效个数+1
        bookList.setUsedSize(currentSize+1);

    }
}
