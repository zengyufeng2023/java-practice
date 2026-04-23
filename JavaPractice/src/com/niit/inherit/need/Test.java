package com.niit.inherit.need;

public class Test {
	public static void main(String[] args) {
		Employee employee = new Employee("Jim",28,"男","软件工程师");
		employee.show();
		Employee employee2 = new Employee("Tom",28,"男","软件工程师");
		employee2.show();
		System.out.println(employee.equals(employee2));
	}

}
