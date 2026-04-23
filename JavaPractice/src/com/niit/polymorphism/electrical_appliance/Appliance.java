package com.niit.polymorphism.electrical_appliance;

public class Appliance {
	public String appliance;
	public String name = "张三";

	public void whetherUse() {
		System.out.println(name + "不开" + appliance);
	}

	public Appliance(String appliance) {
		super();
		this.appliance = appliance;
	}

}
