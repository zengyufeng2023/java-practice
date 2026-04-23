package com.niit.encapsulation.guessing_game;

import java.util.Scanner;

public class MoraGameMachineTest {
	public static Scanner input = new Scanner(System.in);
	// 定义静态属性，接下来直接调用
	public static int userMoreNum;
	public static int userScore = 0;// 用户的初始积分为0

	public static void main(String[] args) {
		MoraGameMachine moraGameMachine = new MoraGameMachine();
		System.out.println("============一起来玩猜拳游戏吧============");
		System.out.print("请问您想玩几局？");
		int gameTime = input.nextInt();// 通过输入以及接下来的for循环来确定进行几次猜拳
		System.out.println("================游戏开始=================");
		for (int i = 0; i < gameTime; i++) {// 猜拳的轮数
			System.out.print("请选择您要出的拳头属性(1.剪刀 2.石头 3.布)：");
			userCreateMore();// 定义方法，实现用户的输入

			// judge实现判断，用户赢返回1，平局返回0，输返回-1
			int judge = judge(userMoreNum, moraGameMachine.getMora());

			if (judge == 1) {// 用户赢
				userScore++;// 用户积分+1
			} else if (judge == -1) {// 机器赢
				int machineScore = moraGameMachine.getScore();// 先get机器的分数
				machineScore++;// 机器积分+1
				moraGameMachine.setScore(machineScore);// set机器的分数
			}
		}
		System.out.println("===============游戏结束===============");
		System.out.println("机器的最终得分是：" + moraGameMachine.getScore());
		System.out.println("您的最终得分是：" + userScore);
		if (userScore > moraGameMachine.getScore()) {
			System.out.println("恭喜取得胜利！\n");
		} else if (userScore < moraGameMachine.getScore()) {
			System.out.println("很遗憾！下次运气会更好哦！\n");
		} else {
			System.out.println("平局！不错哦！\n");
		}
	}

	// 判断输赢（石头剪刀布的输赢判断和最后分值的输赢判断不同，因此这个函数不能用作最后分数的判断）
	public static int judge(int userMore, int machineMore) {
		if (userMore == machineMore) {
			System.out.println("平局！不错哦！\n");
			return 0;// 平局
		} else {// user胜利，条件：1>3,2>1,3>2
			if ((userMore == 1 && machineMore == 3) || (userMore == 2 && machineMore == 1)
					|| (userMore == 3 && machineMore == 2)) {
				System.out.println("恭喜取得胜利！\n");
				return 1;
			}
		}
		// 不满足上述条件，则machine win
		System.out.println("很遗憾！\n");
		return -1;// 不满足上述条件，machine win
	}

	// 实现用户输入
	public static void userCreateMore() {
		do {// 通过循环确保用户输入的是有效值
			userMoreNum = input.nextInt();
			if (userMoreNum < 1 || userMoreNum > 3) {// 1、2、3
				System.out.println("输入错误，请重新输入！");
			} else {
				toMore(userMoreNum);// toMore方法将用户输入的数字转换成具体拳头的值并打印
			}
		} while (userMoreNum < 1 || userMoreNum > 3);
	}

	// 将用户输入的数字转换成具体拳头的值
	public static void toMore(int userMoreNum) {
		switch (userMoreNum) {
			case 1:
				System.out.println("您出的是剪刀！");
				break;
			case 2:
				System.out.println("您出的是石头！");
				break;
			case 3:
				System.out.println("您出的是布！");
				break;
		}
	}

}
