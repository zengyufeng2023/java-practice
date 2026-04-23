package com.niit.cycle_control;

public class Daffodil {
    public static void main(String[] args) {
//		求出所有的水仙花数（各位数字立方之和等于数本身的三位整数）并输出
        int a, b, c, i;
        System.out.print("水仙花数有：");
        for (i = 100; i < 1000; i++) {
            a = i % 10;
            b = i / 10 % 10;
            c = i / 100;
            if (a * a * a + b * b * b + c * c * c == i) System.out.print(i + " ");
        }
    }

}
