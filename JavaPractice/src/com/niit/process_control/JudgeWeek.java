package com.niit.process_control;

import java.util.Scanner;

public class JudgeWeek {
    //	请输入星期几的第一个字母来判断一下是星期几，如果第一个字母一样，则继续 判断第二个字母
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入星期的首字母（不区分大小写）：");
        String str1 = scanner.nextLine().toUpperCase();
        switch (str1) {
            case "M":
                System.out.println("Monday");
                break;
            case "T":
                System.out.println("请输入星期的次字母（不区分大小写）：");
                String str2 = scanner.nextLine().toUpperCase();
                if (str2.equals("U"))
                    System.out.println("Tuesday");
                else
                    System.out.println("Monday");
                break;
            case "W":
                System.out.println("Wednesday");
                break;
            case "F":
                System.out.println("Friday");
                break;
            case "S":
                System.out.println("请输入星期的次字母（不区分大小写）：");
                String str3 = scanner.nextLine().toUpperCase();
                if (str3.equals("A"))
                    System.out.println("Saturday");
                else
                    System.out.println("Sunday");
                break;
        }
    }
}
