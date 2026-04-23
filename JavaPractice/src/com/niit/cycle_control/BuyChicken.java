package com.niit.cycle_control;

public class BuyChicken {
    /*
     * 我国古代数学家张丘建在<<算经>>中出了一道“百钱买百鸡”的问题，题的意思是这样的，
     * 5文钱可以买一只公鸡，3文钱可以买一只母鸡，1文钱可以买3只雏鸡，现在用100文钱买100只鸡, 那么各有公鸡、母鸡雏鸡多少只，请编写程序
     */
    public static void main(String[] args) {
        System.out.println("公鸡" + "\t" + "母鸡" + "\t" + "小鸡");
        for (int cock = 0; cock <= 20; cock++) {
            for (int hen = 0; hen <= 33; hen++) {
                int chick = 100 - cock - hen;
                if (chick % 3 == 0 && 5 * cock + 3 * hen + chick / 3 == 100)
                    System.out.println(cock + "\t" + hen + "\t" + chick);
            }
        }
    }
}
