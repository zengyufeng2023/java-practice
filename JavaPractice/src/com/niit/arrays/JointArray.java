package com.niit.arrays;

import java.util.Arrays;

public class JointArray {
	public static void main(String[] args) {
//		有两个数组:
//			数组a:{7,12,4,9,6,3,9}
//			数组b:{2,6,3,54,2,56,21,33}
//			将两个数组合并为数组c,排序打印输出
		int[] a = { 7, 12, 4, 9, 6, 3, 9 };
		int[] b = { 2, 6, 3, 54, 2, 56, 21, 33 };
		int[] c = new int[a.length + b.length];
		System.arraycopy(a, 0, c, 0, a.length);
		System.arraycopy(b, 0, c, a.length, b.length);
		Arrays.sort(c);
		System.out.println("拼接后的数组：" + Arrays.toString(c));

	}

}
