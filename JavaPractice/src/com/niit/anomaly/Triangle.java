package com.niit.anomaly;

import java.util.Scanner;
/* 写一个方法voidjudge(int a, int b, int c)，判断三个参数是否能构成一个三角形，如果不能抛出异常IllegalArgumentException，
 显示异常信息a，b，c+“不能构成三角形”，如果可以构成则显示三角形三个边长，在主方法中得到命令行输入的三个整数，调用此方法，并捕获异常*/
public class Triangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入三角形三边的长度");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        try {
            sanjiao(a, b, c);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    static void sanjiao(int a, int b, int c) {
        if (a + b > c && a + c > b && b + c > a) {
            System.out.println("三角形的三边长为：" + a + " " + b + " " + c);
        } else {
            throw new IllegalArgumentException("不能构成三角形");
        }
    }
}
