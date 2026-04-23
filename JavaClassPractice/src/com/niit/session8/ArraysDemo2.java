package com.niit.session8;

import java.util.Arrays;

public class ArraysDemo2 {
	public static void main(String[] args) {
		int[] ages = new int[] {10,2,3,7,5,6,4,9,8,1};
//		增强for循环的这个i就是数组的元素
		for (int i : ages) {
//			if(i%2 == 0) {
//				System.out.println(i/2);
//			}else {
//				System.out.println(i*2);
//			}
//			思考：如果使用三目运算符替代if判断
			System.out.println(i%2 == 0 ? i/2 : i*2);
		}
//		数组的排序方法
		Arrays.sort(ages);
		for (int i : ages) {
			System.out.println(i);
		}
//		如果访问数组长度之外的下标，会报数组下标越界异常
		System.out.println(ages[10]);
	}
}
