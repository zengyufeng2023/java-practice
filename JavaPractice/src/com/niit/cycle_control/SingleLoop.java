package com.niit.cycle_control;

public class SingleLoop {
    public static void main(String[] args) {
//		使用do-while单循环打印输出10~100之间所有能同时被5和9整除的整数
        int a = 10;
        System.out.println("10~100之间所有能同时被5和9整除的整数:");
        do {
            if (a % 5 == 0 && a % 9 == 0)
                System.out.println(a);
            a++;
        } while (!(a > 100));
    }

}
