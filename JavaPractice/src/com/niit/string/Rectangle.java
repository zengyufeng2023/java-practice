package com.niit.string;

/*
  问题描述：定义矩形类
      思路：
      属性：长与宽
      行为：对长与宽进行赋值、计算周长和面积。
*/

import java.util.*;

public class Rectangle {
    double length;
    double width;

    void setValues(double length1, double width1) {
        length = length1;
        width = width1;
    }

    double getC() {
        return 2 * (length + width);// 矩形的周长
    }

    double getS() {
        return length * width;// 矩形的面积
    }

}

class TestRectangle {
    public static void main(String args[]) {
        Rectangle rect1 = new Rectangle();
        @SuppressWarnings("resource")
        Scanner sc = new Scanner(System.in);
        double len, wid;
        System.out.println("请输入矩形的长与宽：");
        len = sc.nextDouble();
        wid = sc.nextDouble();

        rect1.setValues(len, wid);
        System.out.println("矩形的长：" + rect1.length);
        System.out.println("矩形的宽：" + rect1.width);
        System.out.println("矩形的周长：" + rect1.getC());
        System.out.println("矩形的面积：" + rect1.getS());
    }
}
