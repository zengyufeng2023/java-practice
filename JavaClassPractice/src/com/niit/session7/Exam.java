package com.niit.session7;

import java.util.Scanner;

public class Exam {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int score = sc.nextInt();
		if (score > 90 && score <= 100) {
			System.out.println("迪士尼一日游");
		} else if (score > 80 && score <= 90) {
			System.out.println("奖励游戏机一台");
		} else if (score > 70 && score <= 80) {
			System.out.println("奖励海底捞一顿");
		} else {
			System.out.println("大嘴巴子一顿！");
		}

	}

}
