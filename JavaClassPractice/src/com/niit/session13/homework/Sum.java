package com.niit.session13.homework;

public class Sum {
	public static void main(String[] args) {
		int ouSum = 0;
		int jiSum = 0;
		for (int i = 1; i <= 100; i++) {
			if(i%2 == 0) {
				ouSum+= i;
			}else {
				jiSum += i;
			}
			
		}
		System.out.println(ouSum);
		System.out.println(jiSum);
	}

}
