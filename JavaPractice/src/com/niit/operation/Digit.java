package com.niit.operation;

import java.util.Scanner;

public class Digit {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("�Ӽ�������һ����λ��������:");
		int a = sc.nextInt();
		System.out.println("��λ�ǣ�" + a % 10);
		System.out.println("ʮλ�ǣ�" + a / 10 % 10);
		System.out.println("��λ�ǣ�" + a / 100 % 10);

	}

}
