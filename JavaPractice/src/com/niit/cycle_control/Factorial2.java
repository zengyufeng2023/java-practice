package com.niit.cycle_control;

public class Factorial2 {
    //	使用while单循环求1！+2！+3！+...+6!+7!。
    public static void main(String[] args) {
        long total = 0;
        for (int i = 7; i > 0; i--) {
            long sum = 1;
            for (int t = i; t > 0; t--) {
                sum = sum * t;
            }
            System.out.println(i + "阶乘的结果：" + sum);
            total += sum;
        }
        System.out.println("阶乘的总和：" + total);
    }

}
