package com.niit.session14.inner;
//静态内部类，不常用
//主类
public class MathUtils {
    public static int add(int a, int b) {
        return a + b;
    }
//    静态内部类
    public static class Calculator {
        public static int subtract(int a, int b) {
            return a - b;
        }
    }
    
    public static void main(String[] args) {
//    	可以直接通过外部类的类名字来调用静态内部类和类中的方法
    	int subtract = MathUtils.Calculator.subtract(1, 1);
    	System.out.println(subtract);
	}
    
}
