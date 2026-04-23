package com.niit.cycle_control;

public class Train {
    public static void main(String[] args) {
//		2006年培养学员8万人，每年增长25%，请问按此增长速度，到哪一年培训学员人数将达到20万人？
        int year = 2006;
        double sum = 8;
        do {
            sum *= 1.25;
            year++;
        } while (!(sum >= 20));
        System.out.println("在" + year + "培训学员人数将达到20万人");

    }

}
