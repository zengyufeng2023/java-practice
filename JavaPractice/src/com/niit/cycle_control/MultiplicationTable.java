package com.niit.cycle_control;

public class MultiplicationTable {
    public static void main(String[] args) {
        int sum = 0;
        for (int i = 1; i < 10; i++) {
            for (int a = 1; a < i + 1; a++) {
                sum = i * a;
                System.out.print(i + "*" + a + "=" + sum + "  ");
            }
            System.out.println("\n");
        }

    }

}
