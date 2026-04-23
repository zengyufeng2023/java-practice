package com.niit.encapsulation.guessing_game;

import java.util.Scanner;

public class Person {
	public int personGuessing() {
		Scanner sc = new Scanner(System.in);
		System.out.print("请出拳:");
		int personNum =sc.nextInt();
		switch (personNum) {
			case 1:
				System.out.println("你出:出剪刀！");
				break;
			case 2:
				System.out.println("你出:出石头！");
				break;
			case 3:
				System.out.println("你出:出布！");
				break;
		}
		return personNum;
	}

}
