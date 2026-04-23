package com.niit.session5;

import java.util.Scanner;

public class Talk {
	public static void main(String[] args) {
		System.out.println("你感觉怎么样？");
//		创建一个Java写好的对象，用于获取键盘输入
		Scanner sc = new Scanner(System.in);
//		Scanner的next()方法用于获取键盘录入，程序执行到这里会挂起，等待用户输入
		sc.next();
		System.out.println("你是故意把它保留的吗？");
		sc.next();
		System.out.println("你是故意的还是不小心的？");
		sc.next();
		sc.close();
		
		
	}

}
