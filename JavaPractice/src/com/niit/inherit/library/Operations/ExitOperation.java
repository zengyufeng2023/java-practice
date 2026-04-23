package com.niit.inherit.library.Operations;

import com.niit.inherit.library.book.BookList;

public class ExitOperation implements IOPeration{
    @Override
    public void work(BookList bookList) {
        System.out.println("退出系统");
        System.exit(0);
    }
}
