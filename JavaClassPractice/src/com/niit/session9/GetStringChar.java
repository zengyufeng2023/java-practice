package com.niit.session9;

import java.util.Scanner;

public class GetStringChar {
	public static void main(String[] args) {
//		从键盘录入一个字符串，逐个字符打印字符串中的字符。
		Scanner sc = new Scanner(System.in);
		String str = sc.next();
//		把字符串转换为字符数组toCharArray()
		char[] charArray = str.toCharArray();
		for (int i = 0; i < charArray.length; i++) {
			System.out.println(charArray[i]);
		}

	}

}
