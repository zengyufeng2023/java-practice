package com.niit.string;

public class Accuracy {
    public static void main(String[] args) {
//		编写一个将实数四舍五入到小数点后第n位的函数，并调用此函数将一个实数舍入到小数点后第2位(是指内部精度而非输出精度)
        double f = 435.546546546;
        int n = 5;
        System.out.println(String.format("%." + n + "f", f));
    }
}
