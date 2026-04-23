package com.niit.session4;

public class Sum {
	public static void main(String[] args) {
//		调用方法时，写的参数称为实参，实参必须和形参一一对应
		sum(20,30);
	}
//	可以求任意两个数的和，括号内的参数称为形参
	public static void sum(int a,int b) {
		System.out.println(a + b);
	}

}
