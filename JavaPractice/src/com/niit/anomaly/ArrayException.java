package com.niit.anomaly;

import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

/* 定义一个整型数组，长度为5。从控制台输入内容，如果输入数据不为整数，则捕获这个异常，并提示“请输入整数”；如果输入内容个数超过5，
  则捕获数组越界产生的异常，提示“输入整数个数不能超过5个”，并打印输出数组中的内容*/
public class ArrayException {
    public static void main(String[] args) throws Exception{
        int[] arr = new int[5];
        int index = 0;
        while (true) {
            try {
                System.out.println("请输入一个整数");
                Scanner sc = new Scanner(System.in);
                int num = sc.nextInt();
                arr[index++] = num;
            } catch (InputMismatchException e) {
                e.printStackTrace();

            } catch (ArrayIndexOutOfBoundsException e) {
                e.printStackTrace();
                System.out.println("数组的容量为5");
                break;
            }
        }

        System.out.print(Arrays.toString(arr));
        System.out.println("输入结束");
    }

}
