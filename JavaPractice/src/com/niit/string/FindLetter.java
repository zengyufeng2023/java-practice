package com.niit.string;

//、编写一个程序,输出一个字符串中的大写英文字母数,小写
//英文字母数以及非英文字母数.
//Strings = “ewgrehWENG235Teng”;
public class FindLetter {
    public static void main(String[] args) {
        String str = "ewgrehWENG235Teng";
        char ch[] = str.toCharArray();
        for (int i = 0; i < ch.length; i++) {
            if (ch[i] <= 'z' && ch[i] >= 'a')
                System.out.print(ch[i]);
        }
        System.out.println();
        for (int i = 0; i < ch.length; i++) {
            if (ch[i] <= 'Z' && ch[i] >= 'A')
                System.out.print(ch[i]);
        }
        System.out.println();
        for (int i = 0; i < ch.length; i++) {
            if (!((ch[i] <= 'Z' && ch[i] >= 'A') || (ch[i] <= 'z' && ch[i] >= 'a')))
                System.out.print(ch[i]);
        }
    }
}
