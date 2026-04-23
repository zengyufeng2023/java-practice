package com.niit.arrays;

import java.util.Iterator;

public class SequenceShift {
	//	有n个整数，使其前面各数顺序向后移m个位置，最后m个数变成最前面的m个数
	public static void main(String[] args) {
		int a[] = { 7, 3, 4, 9, 3, 2, 6, 10, 16, 12, 4 };
		int t = a[a.length - 1];
		for (int i = a.length - 1; i > 0; i--) {
			a[i] = a[i - 1];
		}
		a[0] = t;
		System.out.print(a[0] + " ");
		for (int j = 1; j < a.length; j++) {
			System.out.print(a[j] + " ");
		}

	}

}
