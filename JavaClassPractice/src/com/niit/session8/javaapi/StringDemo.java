package com.niit.session8.javaapi;

public class StringDemo {
	public static void main(String[] args) {
//		最简单，也最节约内存的方法
		String name = "Trout";
//		简单的方式创建，相同的字符串，不会开辟新的内存空间，更节约内存
		String name1 = "Trout";
//		使用new来创建字符串，即使内容一样，也会开辟新的空间
		String gender = "man";
		String gender1 = "man";
	}
}
