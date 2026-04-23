package com.niit.process_control;

import java.util.Scanner;

public class Season {
    public static void main(String[] args) {
//		根据用户输入的月份，打印相应的季节
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入月份：");
        int a = sc.nextInt();
        while (0 < a && a < 13) {
            if (3 <= a && a <= 5) {
                System.out.println("现在是春季");
            } else if (6 <= a && a <= 8) {
                System.out.println("现在是夏季");
            } else if (9 <= a && a <= 11) {
                System.out.println("现在是秋季");
            } else {
                System.out.println("现在是冬季");
            }
            System.exit(0);
        }
        System.out.println("不存在该月份");
    }
}
