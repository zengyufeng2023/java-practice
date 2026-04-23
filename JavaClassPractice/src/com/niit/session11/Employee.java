package com.niit.session11;

import java.util.Date;

/**
 * 员工类
 * @author Trout
 *
 */
public class Employee {
	private String name;
	private String gender;
	private int age;
	private double money;
	public Date birthDay;
	
	public void working() {
		System.out.println(name+"开始工作了");
	}

	public Employee() {
		super();
	}

	public Employee(String name, String gender, int age, double money) {
		super();
		this.name = name;
		this.gender = gender;
		this.age = age;
		this.money = money;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public double getMoney() {
		return money;
	}

	public void setMoney(double money) {
		this.money = money;
	}

}
