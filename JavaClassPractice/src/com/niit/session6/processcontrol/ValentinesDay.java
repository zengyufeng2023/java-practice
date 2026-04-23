package com.niit.session6.processcontrol;

public class ValentinesDay {
	public static void main(String[] args) {
		int money = 520;
		boolean flag = money >= 520;
//		如果if后的括号判断的直接就是一个布尔值，就不要再写==true
		if (flag /* == true */) {
			System.out.println("亲爱的，我爱你！");
		}
		System.out.println(money >= 520? "亲爱的，我爱你！": "");
	}

}
