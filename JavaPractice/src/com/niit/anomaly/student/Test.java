package com.niit.anomaly.student;

import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        try {
            compare();
        } catch (Exception e) {
            System.out.println(e.getMessage());

        }
    }

    public static void compare() throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个长度大于2的名字");
        String name = sc.next();
        System.out.println("请输年龄");
        int age = sc.nextInt();
        if (name.length() >= 2) {
            Student student = new Student(name, age);
            System.out.println(student.toString());

        } else {
            throw new Exception("名字长度小于2");
        }
    }
}
