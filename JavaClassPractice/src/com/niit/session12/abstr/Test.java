package com.niit.session12.abstr;

public class Test {
	public static void main(String[] args) {
//		接口也可以体现多态
		Swim dog = new Dog();
		
//		dog.eat();
		dog.swim();
	}

}
