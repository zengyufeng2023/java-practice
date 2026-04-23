package com.niit.session6.processcontrol;

import java.util.Scanner;

public class DrawLots {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("请抽签：");
		int num = sc.nextInt();
		if(num > 0 && num <=10000) {
			if(num % 2 ==0) {
				System.out.println("等死吧");
			}else {
				System.out.println("恭喜你，获得进入地下城居住的资格！");
			}
			
		}else {
			System.out.println("非法数字，取消抽签资格！");
		}
	}

}
