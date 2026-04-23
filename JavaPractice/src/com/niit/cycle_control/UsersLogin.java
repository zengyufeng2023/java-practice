package com.niit.cycle_control;

import java.util.Scanner;

public class UsersLogin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        for (int i = 3; i > 0; i--) {
            System.out.print("请输入用户名：");
            String username = sc.next();
            System.out.print("请输入密码：");
            String password = sc.next();
            if (username.equals("bella") && password.equals("123456")) {
                System.out.println("登录成功！");
                System.exit(0);
            } else
                System.out.println("你还剩" + (i - 1) + "机会");
        }

    }

}
