package com.niit.session5;

public class Girlfriend {
//	final修饰的变量称为常量，无法被修改
	final double PI= 3.1415926;
	static char gender = 'f';
	int heigth = 170;
	int weigth = 110;
//	访问修饰符：private，限制只能本类访问，其他任何类都不可以
	private void Shopping() {
		System.out.println("亲爱的，我要买个LV包包！");
	}
	public static void main(String[] args) {
		Girlfriend gf = new Girlfriend();
		System.out.println(gender);
		System.out.println(gf.heigth);
		System.out.println(gf.weigth);
		gf.Shopping();
	}
			
	

}
