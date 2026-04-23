package com.niit.anomaly;

import java.util.InputMismatchException;
import java.util.Scanner;
// 写一个方法，从键盘输入一个整数，如果输入的不是整数，则提示输入有误，请重新输入，直到输入正确为止
public class InputInteger {
    public static int num;

    public static void main(String[] args) {
        boolean flag = true;
        while (flag) {
            try {
                input();
                System.out.println(num);
                flag = false;
            } catch (InputMismatchException e) {
                e.printStackTrace();
            }
        }

    }

    public static int input() {
        System.out.println("请输入一个整数：");
        num = new Scanner(System.in).nextInt();
        return num;
    }
}
