package com.niit.cycle_control;

import java.util.Scanner;

public class ContinuousAddition {
    public static void main(String[] args) {
//		给定一个正整数n，求1+2+3+...+n之和并输出
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个数进行连加：");
        int a = sc.nextInt();
        int sum = 0;
        for (int i = a; i > 0; i--) sum += i;
        System.out.println("结果为：" + sum);
    }

}
