package com.niit.cycle_control;

public class Temperature {
    public static void main(String[] args) {
        /*
         * 使用do-while实现：输出摄氏温度与华氏温度的对照表，要求它从摄氏温度0度到250度， 每隔20度为一项，对照表中的条目不超过10条。
         * 转换关系：华氏温度 = 摄氏温度 * 9 /5.0 + 32
         */
        double a = 0;
        double b;
        int i = 0;
        System.out.println("摄氏温度" + "\t\t" + "华氏温度");
        do {
            b = a * 9 / 5.0 + 32;
            System.out.println(a + "\t\t" + b);
            i++;
            a += 20;
        } while (i < 10 && a <= 250);

    }
}
