package com.niit.encapsulation.guessing_game;

import java.util.Scanner;

public class Test {
	public static int machineScore = 0;// 机器的初始积分为0
	public static int personScore = 0;// 用户的初始积分为0
	public static Scanner sc = new Scanner(System.in);
	public static void main(String[] args) {
		int count=0;
		System.out.println("\t******************");
		System.out.println("\t***  猜拳游戏开始  ***");
		System.out.println("\t******************");
		System.out.println("出拳规则:0.剪刀1.石头2.布");
		Next();
		System.out.print("是否结束游戏(y/n)");
		String WhetherEnd = sc.nextLine();
		if(WhetherEnd=="y") {
			Next();
		}else {
			System.out.println("是否开始下一轮(y/n)");
			String Whether = sc.nextLine();
			if(Whether=="y") {
				machineScore = 0;
				personScore = 0;
				Next();
			}else {
				System.out.println("对战次数:"+(++count));
				Next();

			}
		}

	}
	public static void Next() {
		System.out.print("请选择对方角色(1:刘备2:孙权3:曹操)");
		// 选择对方角色
		int a = sc.nextInt();
		Machine machine = new Machine(a);
		System.out.print("请输入你的名字：");
		String personName = sc.nextLine();
		System.out.println(machine.name + "VS" + personName);
		System.out.print("是否要开始吗?(y/n):");
		String WhetherStart = sc.nextLine();
		if (WhetherStart == "y") {
			Person person = new Person();
			int compare1= person.personGuessing();
			int compare2= machine.machineGuessing();
			if(compare1>compare2) {
				personScore++;
				System.out.println("你赢了！");
				System.out.println("你的积分:"+personScore);
			}else if(compare1==compare2) {
				System.out.println("平局！");
				System.out.println("你的积分:"+personScore);
			}
			else {
				System.out.println("你输了！");
				machineScore++;
				System.out.println("你的积分:"+personScore);
			}
		}else {
			End();
		}
	}
	public static void Role() {

	}
	public static void Next2() {

	}

	public static void End() {
		System.out.println("结束游戏！");
		System.exit(0);
	}

}
