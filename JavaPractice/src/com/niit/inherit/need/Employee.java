package com.niit.inherit.need;

public class Employee extends Person {


public Employee(String name, int age, String gender, String position) {
		super(name, age, gender, position);
		// TODO Auto-generated constructor stub
	}

public void show() {
	System.out.println("name:"+name+" age:"+age+" gendre:"+gender+" position:"+position);
}
	
}
