package com.niit.cycle_control;

import java.io.IOException;
import java.util.Scanner;

public class PalindromicNumber {

    public static void main(String[] args) throws IOException {
        String sum = "";
        System.out.println("请输入字符串：");
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        char[] ch = str.toCharArray();// 将String转换为char数组
        for (int i = ch.length - 1; i >= 0; i--) {
            sum += ch[i];
        }
//		if (sum.equals(str))
//			System.err.println(true);
//		else
        System.err.println(sum.equalsIgnoreCase(str));

    }


}
