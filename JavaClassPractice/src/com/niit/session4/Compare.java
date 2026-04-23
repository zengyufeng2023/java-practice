package com.niit.session4;

public class Compare {
	public static void compare(byte a, byte b) {
		System.out.println(a == b);
	}
	public static void compare(short a, short b) {
		System.out.println(a == b);
	}
	public static void compare(int a, int b) {
		System.out.println(a == b);
	}
	public static void compare(long a, long b) {
		System.out.println(a == b);
	}
	public static void main(String[] args) {
		byte a =10;
		byte b = 20;
		compare(a, b);
	}

}
