package com.niit.process_control;

import java.util.Scanner;

public class ScoreGrade {
    /*
     * 从键盘输入一个成绩（0~100），判定等级并打印输出 90~100-优 80~90（不包括）-良 70~80（不包括）-中 60~70（不包括）-及格
     * 60以下-不及格
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入成绩：（0~100）");
        double a = sc.nextDouble();
        while (a >= 0 && a <= 100) {
            if (a >= 90 && a < 100)
                System.out.println("成绩为优秀");
            else if (a >= 80 && a < 90)
                System.out.println("成绩为良好");
            else if (a >= 70 && a < 80)
                System.out.println("成绩为中等");
            else if (a >= 60 && a < 70)
                System.out.println("成绩为合格");
            else
                System.out.println("成绩不合格");
            System.exit(0);
        }
        System.out.println("不存在该成绩");

    }

}
