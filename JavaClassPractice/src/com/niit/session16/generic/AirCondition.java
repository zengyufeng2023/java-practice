package com.niit.session16.generic;

public class AirCondition {
	private String model;
	private double price;
	private double power;
	public AirCondition(String model, double price, double power) {
		super();
		this.model = model;
		this.price = price;
		this.power = power;
	}
	public AirCondition() {
		super();
	}
	public String getModel() {
		return model;
	}
	public void setModel(String model) {
		this.model = model;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public double getPower() {
		return power;
	}
	public void setPower(double power) {
		this.power = power;
	}
	@Override
	public String toString() {
		return "AirCondition [model=" + model + ", price=" + price + ", power=" + power + "]";
	}
	
}
