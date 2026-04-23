package com.niit.session9;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LocalDateTimeDeo {
	public static void main(String[] args) {
//		获取现在的时间
		LocalDateTime now = LocalDateTime.now();
		System.out.println(now);
//		根据传入的值获取指定时间
		LocalDateTime of = LocalDateTime.of(2023,3,10,11,57,0);
		System.out.println(of);
//		日期格式化
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
		String format = dtf.format(of);
		System.out.println(format);
//		获取年份
		System.out.println(of.getYear());
//		日期计算
		System.out.println(of.plusHours(-10000));
		
	}

}
