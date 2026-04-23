package com.niit.cycle_control;

public class Summation2 {
    public static void main(String[] args) {
//		求1到100之间的奇数之和与偶数之和
        int sum1 = 0;
        int sum2 = 0;
        for (int i = 1; i <= 100; i++) {
            if (i % 2 == 0) {
//				偶数
                sum1 += i;
            } else {
                sum2 += i;
            }
        }
        System.out.println("偶数之和：" + sum1);
        System.out.println("奇数之和：" + sum2);
    }
}
