package com.niit.inherit.library.Operations;

import com.niit.inherit.library.book.Book;
import com.niit.inherit.library.book.BookList;

public class DisplayOperation implements IOPeration {

    @Override
    public void work(BookList bookList) {
        System.out.println("展示所有图书");

        int currentSize = bookList.getUsedSize();
        for (int i = 0; i < currentSize; i++) {
            Book book = bookList.gePos(i);
            System.out.println(book);
        }

    }
}
