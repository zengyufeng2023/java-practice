package com.niit.session13;

public class Test {
	public static void main(String[] args) {
		Girlfriend gf = new Girlfriend("小甜甜",17);
		try {
			gf.setAge(17);
		} catch (Exception e) {
		}
		System.out.println(gf.getAge());
	}
}
