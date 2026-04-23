package com.niit.session7.loop;

import java.util.Scanner;

public class UserLogin {
	public static void main(String[] args) {
//		验证用户登录，从键盘输入用户名和密码，如果用户名正确就打印登录成功，如果密码错误就打印请再次输入，然后重新获取用户的输入。
		Scanner sc = new Scanner(System.in);
		System.out.print("请输入用户名：");
		String username = sc.next();
		System.out.print("请输入密码：");
		String password = sc.next();
//		while(true)是定义一个死循环
		while (true) {
//			比较字符串是否相同，用equals()方法
			if(username.equals("trout") && password.equals("123456")) {
				System.out.println("登录成功！");
//				跳出死循环
				break;
			}else {
				System.out.println("登录失败！");
				System.out.print("请输入用户名：");
				username = sc.next();
				System.out.print("请输入密码：");
				password = sc.next();
			}
			
		}
	}

}
