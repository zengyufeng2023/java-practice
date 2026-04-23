package com.niit.session10;

import java.time.LocalDate;
//实体类/javaBean
public class User {
//	属性提取
//	成员变量：定义在类的内部，方法的外部
	String username;
	String password;
	String emial;
	String name;
	String phone;
	char gender;
	LocalDate birthday;
//	方法提取
	public void regiter() {
//		成员变量不需要初始化就可以使用，会有默认值
		System.out.println(emial);
//		局部变量：定义在方法内部
		String username = "张三";
//		局部变量不初始化无法使用
//		变量使用：就近原则
		System.out.println(username);
//		如果想直接使用成员变量，可以借助this关键字
		System.out.println(this.username);
		System.out.println("注册成功！！");
	}
	public void login() {
		System.out.println(emial);
		System.out.println("登录成功！");
	}
	

}
