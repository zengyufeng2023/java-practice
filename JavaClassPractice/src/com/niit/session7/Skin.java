package com.niit.session7;

public class Skin {
	public static void main(String[] args) {
		int levle = 3;
		int price = 182;
		if (levle == 1) {
			System.out.println("最终的价格是：" + price * 0.9);
		} else if (levle == 2) {
			System.out.println("最终的价格是：" + price * 0.8);
		} else if (levle == 3) {
			System.out.println("最终的价格是：" + price * 0.7);
		}
	}

}
