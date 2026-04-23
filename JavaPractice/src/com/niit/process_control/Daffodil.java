package com.niit.process_control;

import java.util.Scanner;

public class Daffodil {
    public static void main(String[] args) {
//		从键盘输入一个三位数，并判断是否是水仙花数(各位数字立方之和等于数本身的三位整数)
        System.out.println("输入一个三位数:");
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b, c, d;
        b = a % 10;
        c = a / 10 % 10;
        d = a / 100 % 10;
        if (b * b * b + c * c * c + d * d * d == a) {
            System.out.println("是水仙花数");
        } else {
            System.out.println("不是水仙花数");
        }
    }

}

