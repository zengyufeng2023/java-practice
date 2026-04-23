package com.niit.process_control;

import java.util.Scanner;

public class Sort {
	//	从键盘输入两个数，按照从小到大的顺序打印出来。
	public static void main(String[] args) {
		int a;
		int b;
		Scanner scanner = new Scanner(System.in);
		System.out.print("请输入第一个数：");
		a = scanner.nextInt();
		System.out.print("请输入第二个数：");
		b = scanner.nextInt();
		if(a>b) {
			System.out.println("排序后："+a+"\t"+b);
		}else {
			System.out.println("排序后："+b+"\t"+a);
		}

	}
}
