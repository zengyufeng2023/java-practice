package com.niit.arrays;

import java.util.Iterator;
import java.util.Scanner;

public class MultipleOperationArrays {
	/*
	 * 有一个数列：8，4，2，1，23，344，12 循环输出数列的值 求数列中所有数值的和 猜数游戏：从键盘中任意输入一个数据，判断数列中是否包含此数。
	 * 使用冒泡排序法从小到大排序该数列。
	 */
	public static void main(String[] args) {
		int[] a = { 8, 4, 2, 55, 23, 34, 12 };
		int sum = 0;
		System.out.print("从键盘中任意输入一个数据:");
		Scanner sc = new Scanner(System.in);
		int b = sc.nextInt();
		int c = 0;
		System.out.print("循环输出数列的值:");
		for (int i = 0; i < a.length; i++) {
			System.out.print(a[i] + " ");
			sum += a[i];
			if (b == a[i])
				c = 1;

		}
		System.out.println();
		System.out.println("\n" + "所有数值的和：" + sum);
		System.out.println("是否包含此数：" + (c == 1));
		for (int i = 0; i < a.length - 1; i++) {
			int j = 0;
			for (; j < a.length - i - 1; j++) {
				if (a[j + 1] > a[j]) {
					int t = a[j];
					a[j] = a[j + 1];
					a[j + 1] = t;
				}

			}
			System.out.print(a[j] + " ");
		}

	}

}