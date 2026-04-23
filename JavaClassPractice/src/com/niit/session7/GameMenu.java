package com.niit.session7;

import java.util.Scanner;

public class GameMenu {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("1.继续游戏");
		System.out.println("2.新游戏");
		System.out.println("3.读取游戏");
		System.out.println("4.选项");
		System.out.println("5.我的奖励");
		System.out.println("6.退出游戏");
		System.out.println("请输入数字选择你要进行的操作：");
		int menu = sc.nextInt();
		switch (menu) {
		case 1:
			System.out.println("继续游戏");
			break;
		case 2:
			System.out.println("新游戏");
			break;
		case 3:
			System.out.println("读取游戏");
			break;
		case 4:
			System.out.println("选项");
			break;
		case 5:
			System.out.println("我的奖励");
			break;
		case 6:
			System.out.println("退出游戏");
			break;
		}
	}

}
