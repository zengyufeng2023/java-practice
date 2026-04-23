package com.niit.arrays;

import java.util.Scanner;

public class BaseConversion2 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("请输入一个数：");
		int num = sc.nextInt();
		System.out.println("转化为二进制数：" + Integer.toString(num, 2));
	}

}
