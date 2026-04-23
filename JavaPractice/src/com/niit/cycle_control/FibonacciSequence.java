package com.niit.cycle_control;

public class FibonacciSequence {
    public static void main(String[] args) {
        int num[] = new int[20];
        num[0] = 0;
        num[1] = 1;
        System.out.println("斐波那契数列前20项的值如下：");
        System.out.print(num[0] + " " + num[1] + " ");
        for (int i = 2; i < 20; i++) {
            num[i] = num[i - 1] + num[i - 2];
            System.out.print(num[i] + " ");
        }

    }

}
