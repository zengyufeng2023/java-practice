package com.niit.session10;

public class TestUser {
	public static void main(String[] args) {
//		要使用一个类里的成员，需要先实例化这个类
		User user = new User();
//		给对象中的属性赋值
		user.username = "Trout";
		user.password = "123456";
//		获取对象中的值
		System.out.println(user.username);
		System.out.println(user.password);
//		调用对象里的方法
		user.regiter();
		user.login();
	}

}
