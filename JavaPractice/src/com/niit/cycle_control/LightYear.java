package com.niit.cycle_control;


public class LightYear {
    /*
     * 指数增长的威力:宇宙的宽度是930亿光年，假设一张纸的厚度是0.1毫米，请计算这张纸要折叠多少次能填满整个宇宙？
     */
    public static void main(String[] args) {
        double a = 930e8;
        double b = 1.057e-20;
        double sum = b * 2;
        int count = 1;
        while (sum < a) {
            count++;
            sum *= 2;
        }
//
        System.out.println("折叠次数" + count);
    }
}
