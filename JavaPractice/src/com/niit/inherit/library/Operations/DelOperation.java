package com.niit.inherit.library.Operations;

import com.niit.inherit.library.book.Book;
import com.niit.inherit.library.book.BookList;

import java.util.Scanner;

public class DelOperation implements IOPeration {

    @Override
    public void work(BookList bookList) {
        System.out.println("删除图书");
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入你要删除图书的名字：");
        String name = sc.nextLine();

//        1.便利数组中是否有该书，有就记录下标
        int index = -1;
        int currentSize = bookList.getUsedSize();
        for (int i = 0; i < currentSize; i++) {
            Book book = bookList.gePos(i);
            if (name.equals(book.getName())) {
                index = i;
                break;
            }
        }
        if (index==-1){
            System.out.println("没有你要删除的书！");
            return;
        }
//        由后往前移位进行删除
        for (int i=index;i<currentSize-1;i++){
            Book book=bookList.gePos(i+1);
            bookList.setBooks(book,i);
        }
//        每次删除都置空
        bookList.setBooks(null,currentSize-1);
        bookList.setUsedSize(currentSize-1);
        System.out.println("删除成功！");
    }
}
