package com.niit.process_control;

import java.util.Scanner;

public class WhetherTriangle {
	public static void main(String[] args) {
		System.out.println("请输入三角形的三条边：");
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		int b = sc.nextInt();
		int c = sc.nextInt();
		if (a + b > c && a + c > b && b + c > a) {
			System.out.println("能构成三角形");
		} else {
			System.out.println("不能构成三角形");
		}
	}

}
