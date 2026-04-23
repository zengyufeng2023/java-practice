package com.niit.session3;

public class Movie {
	
//		打印电影的名字、上映年份、主演、片长、评分等信息
//	成员变量/全局变量,可以使用修饰符，再整个类的范围内都可以使用
	public static String name = "流浪地球2";
	public static int year = 2023;
	public static void main(String[] args) {
//		在方法内定义的叫本地变量或局部变量，不可以使用修饰符
		String leadingArtist = "吴京/刘德华/李雪健...";
		int timeLong = 173;
		double grade = 9.3;
		System.out.println(name);
		System.out.println(year);
		System.out.println(leadingArtist);
		System.out.println(timeLong);
		System.out.println(grade);
	}

}
