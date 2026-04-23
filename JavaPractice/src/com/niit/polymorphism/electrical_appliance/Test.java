package com.niit.polymorphism.electrical_appliance;
public class Test {

	public static void main(String[] args) {
		Fan fan = new Fan("风扇");
		Person(fan);
		Lamp lamp = new Lamp("电灯");
		Person(lamp);
		Television television = new Television("电视机");
		Person(television);
	}

	public static void Person(Appliance a) {
		a.whetherUse();
	}
}