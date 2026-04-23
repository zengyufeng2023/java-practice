package com.niit.cycle_control;

public class Rhombus {
	public static void main(String[] args) {
		int n = 9;
		int b = (n - 1) / 2;
		int a = (2 * n - 4) / 2;
		int c = 1;
		for (int i = 1; i <= n; i++) {
			System.out.print("\t");
			int j = 1;
			int m = 0;
			if (i <= (n + 1) / 2) {
				for (; m < b; m++) {
					System.out.print("   ");
				}
				b--;
				for (; j < 2 * i; j++)
					System.out.print("*" + "  ");
				System.out.println("");
			} else {
				for (; m < c; m++) {
					System.out.print("   ");
				}
				c++;
				for (; j <= a; j++)
					System.out.print("*" + "  ");
				System.out.println("");
				a -= 2;

			}
		}
	}

}
