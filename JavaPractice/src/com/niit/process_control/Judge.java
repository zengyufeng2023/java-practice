package com.niit.process_control;

import java.util.Scanner;

public class Judge {
    public static void main(String[] args) {
//		判断一个整数是奇数还是偶数，打印输出结果
        System.out.print("请输入一个数：");
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        System.out.println("该数是" + (a % 2 == 0 ? "偶数" : "奇数"));
    }
}
