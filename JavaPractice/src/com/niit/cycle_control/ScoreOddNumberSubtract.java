package com.niit.cycle_control;


public class ScoreOddNumberSubtract {
    public static void main(String[] args) {
//		 求1-1/3+1/5-1/7+...-1/99+1/101之和。
        double sum = 0;
        int i = 0;
        for (int a = 1; a < 6; a += 2) {
            i++;
            if (i % 2 == 0) sum -= 1.0 / a;
            else sum += 1.0 / a;
        }

//		int i;
//		int j = 1;
//		double sum = 0;
//		for(i=1;i<6;i+=2){
//			sum += 1.0/i * j;
//			j = -j;
//		}
        System.out.println("结果为：" + sum);
    }

}
