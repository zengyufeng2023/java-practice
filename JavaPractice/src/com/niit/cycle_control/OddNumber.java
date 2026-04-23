package com.niit.cycle_control;

public class OddNumber {
    public static void main(String[] args) {
//		求1*3*5*...*19之积
        int a = 1;
        int sum = 1;
        for (; a < 20; a++) {
            while (!(a % 2 == 0)) {
                sum *= a;
                System.out.println("a等于" + a + "结果为：" + sum);
                break;
            }

        }
        System.out.println("结果为：" + sum);

    }

}