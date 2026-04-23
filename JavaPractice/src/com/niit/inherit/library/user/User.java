package com.niit.inherit.library.user;

import com.niit.inherit.library.Operations.IOPeration;
import com.niit.inherit.library.book.BookList;

public abstract class User {

    protected String name;
//    只是定义数组但是没有初始化内存都段分配

    protected IOPeration[] ioPerations;

    public User(String name) {
        this.name = name;
    }

    public abstract int menu();

    public void doOperation(int choice, BookList bookList){
 //        是一个对象
        ioPerations[choice].work(bookList);
    }


}
