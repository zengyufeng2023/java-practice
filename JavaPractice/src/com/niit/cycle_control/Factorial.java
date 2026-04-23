package com.niit.cycle_control;

public class Factorial {
    //	用循环程序求10的阶乘
    public static void main(String[] args) {
        int i = 10;
        int sum = 1;
        for (; i > 0; i--) {
            sum = sum * i;
        }
        System.out.println("结果：" + sum);
    }

}
