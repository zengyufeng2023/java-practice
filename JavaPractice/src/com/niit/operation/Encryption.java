package com.niit.operation;

import java.util.Scanner;

public class Encryption {
	public static void main(String[] args) {

		/*某个公司采用公用电话传递数据，数据是四位的整数，在传递过程中是加密的，加密规则如下:
		 * 每位数字都加上5.然后除以10的余数代替该数字，再将第一位和第四位交换，第二位和第三位交换。
		 * 输入四位号码，求加密后的号码为多少?
		 */
		Scanner sc=new Scanner(System.in);
		System.out.print("请输入一个四位数：");
		int number=sc.nextInt();
		double a,b,c,d;
		a=(number%10+5)/10.0;//个位
		b=(number/10%10+5)/10.0;//十位
		c=(number/100%10+5)/10.0;//百位
		d=(number/1000%10+5)/10.0;//千位
		double t = 0;
		t=a;
		a=d;
		d=t;
		t=b;
		b=d;
		d=t;
		System.out.println("加密后的数据："+a+"\t"+b+"\t"+c+"\t"+d);
	}

}
