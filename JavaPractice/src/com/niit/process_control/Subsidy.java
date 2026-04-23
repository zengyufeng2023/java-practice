package com.niit.process_control;

import java.util.Scanner;

public class Subsidy {
	public static void main(String[] args) {
		/*
		 * 某用户出差，根据出差星期发放津贴（如果不满一周算一周）， 每周的津贴是500元， 求该用户出差一次的津贴，出差天数由键盘输入
		 */
		Scanner sc = new Scanner(System.in);
		System.out.println("请输入出差天数：");
		int a = sc.nextInt();
		if (a % 7 == 0) {
			System.out.println("津贴数额是：" + (a / 7) * 500);
		} else {
			System.out.println("津贴数额是：" + (a / 7 + 1) * 500);
		}
	}

}
