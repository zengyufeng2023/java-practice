package com.niit.session8;

public class FindMax {
//	已知数组元素为{5,22,3,10,11,42}
//	请找出数组中最大的值并打印到控制台。

	public static void main(String[] args) {
		int[] ages ={5,22,3,10,11,42};
//		定义一个变量来接收最大值
		int max = ages[0];
//		因为max的值就是数组的第一个元素，所以循环可以从第二个元素，也就是下标为1的元素开始比较
		for (int i = 1; i < ages.length; i++) {
			max = max < ages[i] ? ages[i] : max;
		}
		System.out.println(max);
		
	}

}
