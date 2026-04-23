package com.niit.arrays;

/**
 * 有一个排好序整型数组,1,2,3,4,5,6,7,8,9,10,11,12,33,55,88,
 * 请输入一个数，查找其在数组中出现的下标，使用二分法查找。
 */
import java.util.Scanner;

public class FindSubscript {
	public static void main(String[] args) {
		int[] array = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 33, 55, 88 };
		Scanner scanner = new Scanner(System.in);
		System.out.println("请从键盘输入一个数：");
		int number = scanner.nextInt();
		int start = 0;
		int end = array.length - 1;
		boolean flag = false;
		int middle = 0;
		while (start <= end) {
			middle = (start + end) / 2;
			if (array[middle] == number) {
				flag = true;
				break;
			}
			if (number > array[middle]) {
				start = middle + 1;
			} else {
				end = middle - 1;
			}
		}
		if (flag) {
			System.out.println("数组中存在该值，下标为：" + middle);
		} else {
			System.out.println("很遗憾，不存在该值！");
		}
	}
}
