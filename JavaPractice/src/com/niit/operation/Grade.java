package com.niit.operation;

import java.util.Scanner;

public class Grade {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("请输入数学成绩：(满分100)");
		int math = sc.nextInt();
		System.out.println("请输入语文成绩：(满分100)");
		int chinese = sc.nextInt();
		System.out.println("请输入英语成绩：(满分100)");
		int english = sc.nextInt();
		System.out.print("总分："+(math+chinese+english));
		System.out.print("\t平均分："+(math+chinese+english)/3);


	}

}
