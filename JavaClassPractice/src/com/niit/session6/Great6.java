package com.niit.session6;

import java.util.Scanner;
//数字6是一个真正伟大的数字，键盘录入两个整数如果其中一个为 6，最终结果输出true。如果它们的和为 6的倍数。最终结果输出true。其他情况都是false

public class Great6 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("输入第一个数字：");
		int a = sc.nextInt();
		System.out.print("输入第一个数字：");
		int b = sc.nextInt();
		System.out.println((a == 6 || b == 6) || (a + b) % 6 == 0);

	}
}
