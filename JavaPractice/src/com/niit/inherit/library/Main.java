package com.niit.inherit.library;

import com.niit.inherit.library.book.BookList;
import com.niit.inherit.library.user.AdminUser;
import com.niit.inherit.library.user.NormalUser;
import com.niit.inherit.library.user.User;

import java.util.Scanner;

public class Main {
//    利用了向上转型来确定此时到底是什么对象
    public static User login(){
        System.out.println("请输入你的名字：");
        Scanner sc = new Scanner(System.in);
        String username=sc.nextLine();
        System.out.println("请输入你的身份:1->管理员，0->普通用户");
        int choice=sc.nextInt();
        if (choice==1){
            return new AdminUser(username);
        }else {
            return new NormalUser(username);
        }
    }

    public static void main(String[] args) {
//        准备数据
        BookList bookList = new BookList();
//        登录
        User user=login();
        while (true){
            int choice=user.menu();
            user.doOperation(choice,bookList);
        }


    }
}
