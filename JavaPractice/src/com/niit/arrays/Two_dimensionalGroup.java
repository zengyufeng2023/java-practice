package com.niit.arrays;


/*二维数组：利用二维数组保存如下值，每一行对应一个一维数组并遍历输出，要求每一个一维数组在一行打印
1,2,4,6
6,7,12,6,
7,3,4,5*/
public class Two_dimensionalGroup {
	public static void main(String[] args) {
		int[][] a = { { 1, 2, 4, 6 }, { 6, 7, 12, 6 }, { 7, 3, 4, 5 } };
		for (int i = 0; i < a.length; i++) {
			for (int j = 0; j < a[i].length; j++) {
				System.out.print(a[i][j] + " ");
			}
			System.out.println();
		}

	}
}
