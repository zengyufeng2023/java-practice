package com.niit.session12;

public class Student extends Person{
	public void show() {
		System.out.println("学生"+getName()+","+getAge()+"岁");
	}

	public Student() {
		super();
	}

	public Student(String name, int age) {
		super(name, age);
	}
	

}
