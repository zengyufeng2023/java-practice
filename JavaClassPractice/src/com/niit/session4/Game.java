package com.niit.session4;

public class Game {
	
//最简单的方法的定义，定义完了不会自动执行，需要调用才会执行
	public static void playGame() {
		System.out.println("选英雄");
		System.out.println("进入游戏");
		System.out.println("对线");
		System.out.println("崩盘");
		System.out.println("喷队友");
		System.out.println("送人头");
		System.out.println("二十投");
	}
//	mian方法可以放在类内部的任何地方，程序都会从main方法开始执行
	public static void main(String[] args) {
//		调用方法
		playGame();
	}
}
