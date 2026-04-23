package com.niit.cycle_control;

public class SameCage {
    /*
     * 鸡兔同笼是我国古代著名的趣题之一。大约在1500年前，《孙子算经》中记载了这样一道题：
     * 今有雉兔同笼，上有35个头，下有94足，问鸡兔各几只？试编写程序解决这个问题。
     */
    public static void main(String[] args) {
        int chicken = 0;
        for (; chicken <= 35; chicken++) {
            int rabbit = 35 - chicken;
            if (chicken * 2 + rabbit * 4 == 94) {
                System.out.println("鸡的数量：" + chicken);
                System.out.println("兔的数量：" + rabbit);
            }
        }

    }

}
