package com.niit.arrays;

import java.util.Random;

public class RandomNumber {
	public static void main(String[] args) {
		int[] array = new int[50];
		Random random = new Random();
		for (int i = 0; i < array.length; i++) {
			array[i] = random.nextInt(50) + 1;
			System.out.print(array[i] + " ");
		}
		for (int i = 0; i < array.length - 1; i++) {
			for (int j = 0; j < array.length - i - 1; j++) {
				if (array[j] > array[j + 1]) {
					int tmp = array[j];
					array[j] = array[j + 1];
					array[j + 1] = tmp;
				}
			}
		}
		for (int i = 0; i < array.length; i++) {
			int conut = 0;// 定义每一个数出现的次数
			for (int j = 0; j < array.length; j++) {
				if (array[i] == array[j]) {
					conut++;
				}
			}
			if (i == 49||(i < 49 && array[i] != array[i + 1] && conut != 0)) {
				System.out.println(array[i] + "出现的次数为：" + conut + " 次");
			}
		}
	}
}
