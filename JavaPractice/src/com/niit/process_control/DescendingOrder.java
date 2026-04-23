package com.niit.process_control;

import java.util.Scanner;

public class DescendingOrder {
    public static void main(String[] args) {
//		从键盘输入三个整数，降序输出
        Scanner sc = new Scanner(System.in);
        System.out.print("第一个数字:");
        int a = sc.nextInt();
        System.out.print("第二个数字:");
        int b = sc.nextInt();
        System.out.print("第三个数字:");
        int c = sc.nextInt();
        System.out.println("排序结果为：");
        if (a < b) {
            if (c > b) {
                System.out.println(a + "\t" + b + "\t" + c);
            } else if (c < a) {
                System.out.println(c + "\t" + a + "\t" + b);
            } else {
                System.out.println(a + "\t" + c + "\t" + b);
            }
        } else {
            if (a < c) {
                System.out.println(b + "\t" + a + "\t" + c);
            } else if (c < b) {
                System.out.println(c + "\t" + b + "\t" + a);
            } else {
                System.out.println(b + "\t" + c + "\t" + a);
            }
        }
    }

}
