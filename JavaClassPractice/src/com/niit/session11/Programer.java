package com.niit.session11;

import java.util.Date;

public class Programer extends Employee{
	private String record;
	public Date birthDay;
	
	@Override
	public void working() {
		Date birthDay = new Date();
//		如果有多个重名方法：就近原则
		System.out.println(birthDay);
//		如果想调用本类的成员变量，使用this关键字
		System.out.println(this.birthDay);
//		如果想要调用父类中的成员变量，使用super关键字
		System.out.println(super.birthDay);
//		获取来自父类的属性，需要使用getName()
		System.out.println(getName()+"开始打代码了");
	}

	public Programer() {
//		super()是父类的构造方法
		super();

	}


	public Programer(String record,String name, String gender, int age, double money) {
		super(name, gender, age, money);
		this.record = record;
	}
	

	public String getRecord() {
		return record;
	}

	public void setRecord(String record) {
		this.record = record;
	}
	

}
