package com.niit.session13;
//用户自定义异常，需要继承Throwable或者其子类
public class AgeException extends RuntimeException{
	private static final long serialVersionUID = 1L;
//添加构造方法来调用父类的构造方法
	public AgeException() {
		super();
	}
//如果这个异常要打印消息，就调用其他构造方法
	public AgeException(String message) {
		super(message);
	}
	
	

}
