package com.niit.operation;

import java.util.Scanner;

public class Summation {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("请输入数字：");
		int number = sc.nextInt();
		System.out.print("请输入要加的次数：");
		int count = sc.nextInt();
		int a = 0;
		int total = 0;
		for (int i = 0; i < count; i++) {
			a = number + a;
			number = number * 10;
			total += a;
			System.out.println("第" + (i + 1) + "项的值：" + a);

		}
		System.out.println("总计：" + total);

	}

}
