package com.niit.arrays;

public class FindMaxArrays {
	public static void main(String[] args) {
		int[] ages = { 7, 3, 4, 9, 3, 2, 6, 10, 16, 12, 4 };
//		max为数组的第一个数，循环从第二个开始
		int max = ages[0];
		int min = ages[0];
		for (int i = 1; i < ages.length; i++) {
			max = max < ages[i] ? ages[i] : max;
			min = min > ages[i] ? ages[i] : min;

		}
		System.out.println("最大值"+max);
		System.out.println("最小值"+min);
	}

}
