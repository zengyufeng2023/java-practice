package com.niit.session6;

import java.util.Scanner;

public class Ternary {
//输入两个数字，打印较大的一个
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("请输入第一个数字：");
		int a = sc.nextInt();
		System.out.println("请输入第二个数字：");
		int b = sc.nextInt();
//		三目运算符，如果a > b结果为true,最终就会得到a,否则得到b
		System.out.println("较大的数字是："+(a > b ? a : b));
//		用于替代一些简单的if...else判断

	}

}
