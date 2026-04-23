package com.niit.session10;

public class TestClass {
	public static void main(String[] args) {
		Girlfriend gf = new Girlfriend("小丹丹","萌妹子",19);
//		gf.age = -18;
//		gf.name = "小甜甜";
//		gf.gender = "小仙女";
//		gf.setAge(18);
//		System.out.println(gf.name);
//		System.out.println(gf.gender);
//		System.out.println(gf.getAge());
		System.out.println("开始上班了");
		Cleanner cleanner = new Cleanner();
		cleanner.setName("小冰冰");
		cleanner.cleaning();
		Programer programer = new Programer();
		programer.setName("大刘");
		programer.coding();
	}
}
