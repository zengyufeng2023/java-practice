package com.niit.session3;

public class Variable1 {
	public static void main(String[] args) {
//		定义时直接赋值，如果没有初始化就没有办法使用这个变量
		int a = 10;
		System.out.println(a);
//		变量可以先定义再赋值
		int b;
		b = 20;
		System.out.println(a + b);
//		同一个语句可以定义多个变量，分号代表一个语句结束
		int c = 30, d = 40, e = 40;
		
	}

}
