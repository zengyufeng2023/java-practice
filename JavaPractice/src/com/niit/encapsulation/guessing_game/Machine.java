package com.niit.encapsulation.guessing_game;

import java.util.Random;

public class Machine {

	String name;
	int a;

	public Machine(int a) {
		super();
		this.a = a;
	}

	public void machineRole() {
		switch (a) {
			case 1:
				name = "刘备";
				break;
			case 2:
				name = "孙权";
				break;
			case 3:
				name = "曹操";
				break;
		}
	}

	public int machineGuessing() {

		Random r = new Random();
		int machinenNum = r.nextInt(3);
		switch (machinenNum) {
			case 0:
				System.out.println(name + "出拳:出剪刀！");
				break;
			case 1:
				System.out.println(name + "出拳:出石头！");
				break;
			case 2:
				System.out.println(name + "出拳:出布！");
				break;
		}
		return machinenNum;
	}

}
