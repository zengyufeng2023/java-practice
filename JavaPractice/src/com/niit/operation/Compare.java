package com.niit.operation;

public class Compare {
	public static void main(String[] args) {
		int num1 = 4;
		int num2 = 6;
		System.out.println("交換前：\n"+"num1="+num1+"\tnum2="+num2);
//		使用异或的方法，只适用于整型变量，不适用于浮点型
		num1 = num1^num2;
		num2 = num1^num2;
		num1 = num1^num2;
		System.out.println("交換后：\n"+"num1="+num1+"\tnum2="+num2);
	}

}
