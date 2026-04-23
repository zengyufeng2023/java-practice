package com.niit.session6;

import java.util.Scanner;

public class Date {
	/*
	 * 您和您的相亲对象在餐厅里面正在约会 键盘录入两个整数，表示你和你约会对象第一印象的评分。(手动录入0~10之间的整数，不能录其他。
	 * 如果你的时髦程度大于你对象的时髦程度，相亲就成功，输出true。否则输出false。
	 */
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("请男生输入你对女生的评分：");
		int boy = sc.nextInt();
		System.out.print("请女生输入你对男生的评分：");
		int girl = sc.nextInt();
		System.out.println("相亲结果："+(boy<girl));
		sc.close();
		
	}

}
