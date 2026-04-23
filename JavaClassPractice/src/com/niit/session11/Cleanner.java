package com.niit.session11;

public class Cleanner extends Employee{
	
//	由于保洁小妹没有自己的属性，所以构造方法里面直接调用父类的构造方法
	public Cleanner() {
		super();
	}

	public Cleanner(String name, String gender, int age, double money) {
		super(name, gender, age, money);
	}
	//如果在子类中写了和父类一模一样的方法定义，这就是方法的重写
//	方法的重写一般会加上@Override帮助检验语法
//	子类的访问修饰符不能比父类的严格
	@Override
	public void working() {
//		获取来自父类的属性，需要使用getName()
		System.out.println(getName()+"开始搞清洁了");
	}

}
