package com.niit.polymorphism.electrical_appliance;

public class Fan extends Appliance {
	public Fan(String appliance) {
		super(appliance);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void whetherUse() {
		System.out.println(name + "开" + appliance);
	}

}
