package com.niit.session14;


//用户登录：创建一个方法实现用户登录，创建一个方法，实现登录功能，考虑到参数为空的情况
public class UserService {
//	静态常量，可以在任何地方直接调用
	private static final String NAME= "trout";
	private static final String PASS= "123456";
	
	public static void login(String username, String password) {
//		如果要对字符串进行操作，尽量把不为空的字符串放在.操作符的前面来预防空指针异常
		if(NAME.equals(username) && PASS.equals(password)) {
			System.out.println("登录成功！");
		}else {
			System.out.println("用户名或密码错误");
		}
	}
	public static void main(String[] args) {
		login(null,"123456");
	}
}
