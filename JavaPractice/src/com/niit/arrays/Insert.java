package com.niit.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class Insert {
	public static void main(String[] args) {
//		有一个已经排好序的数组。现输入一个数，要求按原来的规律将它插入数组中
		int[] a = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
		Scanner sc = new Scanner(System.in);
		System.out.println("请输入一个数：");
		int b = sc.nextInt();
		int[] c = new int[a.length + 1];
		int i = 0;
		for (; i < c.length; i++) {
			if (i < a.length)
				c[i] = a[i];
			if (i == a.length)
				c[i] = b;
		}
		Arrays.sort(c);
		System.out.println("插入一个数重新排序后的数组：" + Arrays.toString(c));

	}

}

