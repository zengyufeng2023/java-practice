package com.niit.cycle_control;

public class Series {
    public static void main(String[] args) {
//		有数列：9，99，999，9999...，编程计算前10项的值
        int i;
        long sum = 0;
        long num = 9;
        long a = 0;
        for (i = 0; i < 10; i++) {
            a += num;
            sum += a;
            num = num * 10;
            System.out.println("第" + (i + 1) + "项的值：" + a);
        }
        System.out.println("总计：" + sum);
    }

}
