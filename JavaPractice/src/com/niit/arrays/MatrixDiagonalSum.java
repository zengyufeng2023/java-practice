package com.niit.arrays;

import java.util.Scanner;

public class MatrixDiagonalSum {
	//	求一个3*3矩阵对角线元素之和
	public static void main(String[] args) {
		@SuppressWarnings("resource")
		Scanner sc = new Scanner(System.in);
		System.out.println("请输入阶数：");
		int n = sc.nextInt();
		System.out.println("请输入" + n + "*" + n + "阶的数组");
		int[][] a = new int[n][n];
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				a[i][j] = sc.nextInt();
			}
		}
		int sum = 0;
		for (int k = 0; k < n; k++) {
			sum += a[k][k];
		}
		System.out.println("对角线元素之和" + sum);
	}

}
