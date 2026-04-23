package com.niit.session12.abstr;
//如果继承了一个抽象类，就必须实现里面所有的抽象方法，或者把自己也变成抽象类
public class Programer extends Employee{
	public static void main(String[] args) {
		Employee programer = new Programer();
		programer.working();
	}

	@Override
	public void working() {
		System.out.println("打代码！");
	}
	

}
