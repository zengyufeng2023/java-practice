package com.niit.session5;

public class Game {
	int a = 0;
	
	public void playGame() {
		System.out.println("选英雄");
		System.out.println("进入游戏");
		System.out.println("对线");
		System.out.println("崩盘");
		System.out.println("喷队友");
		System.out.println("送人头");
		System.out.println("二十投");
	}
	public static void main(String[] args) {
//		实例化一个类，注意，这里创建的是当前类的对象，类的名字要和上面定义的一样
		Game game = new Game();
//		通过类的对象来调用类的方法
		game.playGame();
//		也可以调用类的成员变量
		System.out.println(game.a);
	}
}
