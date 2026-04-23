package com.niit.operation;

import java.util.Scanner;

public class TriangleArea {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("请输入三角形的长：");
        int length = sc.nextInt();
        System.out.print("请输入三角形的高：");
        int height = sc.nextInt();
        System.out.println("三角形的面积为：" + length * height);


    }

}
