package com.niit.session4;

public class Area {
//	我要做什么？
//	做这件事需要什么数据？
//	定义一个方法，求矩形的面积
//	如果要将计算的结果返回给调用放，则需要把方法定义时写的void改成你想要返回的数据类型
//	还要在方法体内加上return语句
	public static int retangle(int length, int width) {
		return length * width;
	}
	
//	定义一个方法，求圆形的面积
	public static double circular(int r) {
		System.out.println("求圆形的面积");
//		return语句必须放在方法的最后一行
		return Math.PI*r*r;
	}
	public static void main(String[] args) {
		int retangle = retangle(2,3);
		double circular = circular(2);
		System.out.println(retangle + circular);
//		System.out.println(retangle(2,3) + circular(2));
	}

}
