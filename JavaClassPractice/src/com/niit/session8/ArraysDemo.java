package com.niit.session8;

public class ArraysDemo {
	public static void main(String[] args) {
		int[] ages = new int[] {18,19,20,21,22};
//		数组的遍历，如果你要对数组具体某个下标操作的时候使用，length是数组的长度属性
		for (int i = 0; i < ages.length; i++) {
			System.out.println(ages[i]);
		}
//		增强for循环遍历数组，如果不需要使用下标，就可以使用增强for循环
		for (int i : ages) {
			System.out.println(i);
			
		}
		
	}
	

}
