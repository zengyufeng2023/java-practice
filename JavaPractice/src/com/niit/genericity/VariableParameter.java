package com.niit.genericity;

public class VariableParameter {
    public static void main(String[] args) {
        System.out.println(sum(10,20));
        System.out.println(sum(10,20,30));
        System.out.println(sum(10,20,30,40));
        System.out.println(sum(10,20,30,40,50));

    }
//    变量其实是一个数组
//    如果包含多种参数，可变参数放到最后
    public  static int sum(int b,int...a){
        int sum=0;
        for (int i:a){
            sum+=i;
        }
        return sum;
    }
}
