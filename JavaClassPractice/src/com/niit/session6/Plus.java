package com.niit.session6;

public class Plus {
	public static void main(String[] args) {
		/*
		 * ++和--可以放在变量的前面也可以放在变量的后面。 
		 * 如果是单独写一行，放前面和后面的结果是一样的。
		 */
		int a = 1;
		a++;
		System.out.println(a);//2
		++a;
		System.out.println(a);//3
		a--;
		System.out.println(a);//2
		--a;
		System.out.println(a);//1
//		如果是和别的代码一起使用，比如用于打印，写在前面是先计算后使用，写在后门的是先使用后计算。
		System.out.println(a++);//1
		System.out.println(++a);//3

	}
}
