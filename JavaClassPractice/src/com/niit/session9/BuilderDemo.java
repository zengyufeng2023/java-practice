package com.niit.session9;

public class BuilderDemo {
	public static void main(String[] args) {
		StringBuilder s1 = new StringBuilder("唱");
//		使用append进行字符串拼接，不会产生新的字符串，节约内存
		s1.append("跳").append("rap").append("篮球");
//		字符串反转
		s1.reverse();
		System.out.println(s1);
	}

}
