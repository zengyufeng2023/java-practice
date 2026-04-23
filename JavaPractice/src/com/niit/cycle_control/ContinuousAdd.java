package com.niit.cycle_control;

public class ContinuousAdd {
    //	1~10之间的整数相加，得到累加值大于20的当前数
    public static void main(String[] args) {
        int sum = 0;
        int i = 0;
        do {
            i++;
            sum += i;
        } while (!(sum > 20 || i > 10));
        System.out.println("加到第" + i + "个数");
        System.out.println("累加值大于20的当前数：" + sum);

    }

}
