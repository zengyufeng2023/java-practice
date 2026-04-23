package com.niit.cycle_control;

public class Summation {
    public static void main(String[] args) {
//		求1+4+7+……+100之和。
        int a = 1;
        int sum = 0;
        do {
            sum += a;
            a += 3;

        } while (!(a > 100));
        System.out.println("结果是：" + sum);
    }

}
