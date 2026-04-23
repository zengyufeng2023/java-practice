package com.niit.process_control;

import java.util.Scanner;

public class DeductionWage {
    /*
     * 企业发放的奖金根据利润提成。利润(I)低于或等于10万元时，奖金可提10%；利润高于10万元，低于20万元时，
     * 低于10万元的部分按10%提成，高于10万元的部分，可可提成7.5%；20万到40万之间时，高于20万元的部分，
     * 可提成5%；40万到60万之间时高于40万元的部分，可提成3%；60万到100万之间时，高于60万元的部分，
     * 可提成1.5%，高于100万元时，超过100万元的部分按1%提成，从键盘输入当月利润I，求应发放奖金总数？
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入利润:(单位：万元)");
        int a = sc.nextInt();
        if (a <= 10) {
            System.out.println("提成为：" + (a * 0.1));
        } else if (10 < a && a <= 20) {
            System.out.println("提成为：" + (10 * 0.1 + (a - 10) * 0.07));
        } else if (20 < a && a <= 40) {
            System.out.println("提成为：" + (10 * (0.1 + 0.075) + (a - 20) * 0.05));
        } else if (40 < a && a <= 60) {
            System.out.println("提成为：" + (10 * (0.1 + 0.075) + 20 * 0.05 + (a - 40) * 0.03));
        } else if (60 < a && a <= 100) {
            System.out.println("提成为：" + (10 * (0.1 + 0.075) + 20 * (0.05 + 0.03) + (a - 60) * 0.015));
        } else {
            System.out.println("提成为：" + (10 * (0.1 + 0.075) + 20 * (0.05 + 0.03) + 40 * 0.015 + (a - 100) * 0.001));
        }

    }

}
