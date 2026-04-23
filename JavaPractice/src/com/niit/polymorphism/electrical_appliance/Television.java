package com.niit.polymorphism.electrical_appliance;

public class Television extends Appliance {

	public Television(String appliance) {
		super(appliance);
		// TODO Auto-generated constructor stub
	}

	public void whetherUse() {
		System.out.println(name + "开" + appliance);
	}
}
