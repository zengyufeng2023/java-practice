package com.niit.session9;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DateDemo {
	public static void main(String[] args) throws ParseException {
//		new Date()可以获取到现在的时间
		Date date = new Date();
		System.out.println(date);
		Date date2 = new Date(1678419299011L);
		System.out.println(date2);
		
		System.out.println(date2.getTime());
//		过时的方法，会有一条杠
		System.out.println(date2.getYear());
//		日期的格式化：将英文格式的日期转成你想要的格式
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy年MM月dd日 HH:mm:ss");
		String format = sdf.format(date);
		System.out.println(format);
//		String类型转日期
		String strDate = "2023年03月10日 11:44:37";
		Date parse = sdf.parse(strDate);
		System.out.println(parse);
		
		
	}

}
