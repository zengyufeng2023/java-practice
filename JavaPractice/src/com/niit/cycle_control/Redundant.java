package com.niit.cycle_control;

import java.util.Scanner;

public class Redundant {
    public static void main(String[] args) {
        System.out.println("请输入除数和被除数：");
        int a, num = 0;
        Scanner sc = new Scanner(System.in);
        int dividend = sc.nextInt();
        int divisor = sc.nextInt();
        while (dividend >= divisor) {
            dividend -= divisor;
            num++;
        }
        System.out.println("商" + num + "余数" + dividend);

    }

}
