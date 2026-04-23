package com.niit.session12;

public class Teacher extends Person{
	@Override
	public void show() {
		System.out.println("老师"+getName()+","+getAge()+"岁");
	}

	public Teacher() {
		super();
	}

	public Teacher(String name, int age) {
		super(name, age);
	}

}
