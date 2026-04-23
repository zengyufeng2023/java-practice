package com.niit.session9;

public class Cloudy {
//	有一个字符串 “It is cloudy tomorrow”
//	1)统计字符串中字母o出现的个数。
public static void main(String[] args) {
	String str = "It is cloudy tomorrow";
	char[] charArray = str.toCharArray();
	int count = 0;
	for (int i = 0; i < charArray.length; i++) {
//		判断字符是否相同用==
		if(charArray[i] == 'o') {
			count++;
		}
	}
	System.out.println(count);
//	2)将字符串转换成一个字符串数组，要求每个数组元素都是一个有意义的英文单词，并打印输出。
//	split()可以将字符串按照指定的字符串进行切割
	String[] split = str.split(" ");
	for (int i = 0; i < split.length; i++) {
		System.out.println(split[i]);
	}
	
}

}
