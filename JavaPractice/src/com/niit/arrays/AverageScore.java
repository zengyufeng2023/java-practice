package com.niit.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class AverageScore {
	public static void main(String[] args) {
		int[] scores = new int[6];
		int sum = 0;
//		输入成绩
		for (int i = 0; i < scores.length; i++) {
			System.out.print("请输入" + (i + 1) + "评委的打分：");
			Scanner sc = new Scanner(System.in);
			int input = sc.nextInt();
			scores[i] = input;
		}
		Arrays.sort(scores);
		System.out.println("排序后的成绩：" + Arrays.toString(scores));
		for (int j = 1; j < scores.length - 1; j++) {
			sum += scores[j];
		}
		double average = sum / 4.0;
		System.out.println("平均分为：" + average);

	}
}
