package com.niit.string;

/*有一个字符串 “itis cloudy tomorrow”
1)统计字符串中字母o出现的个数。
2)将字符串转换成一个字符串数组，要求每个数组元素都是一个有意义的英文单词，并打印输出*/
public class StringSearch {
    public static void main(String[] args) {
        String str = "itis cloudy tomorrow";
        char find = 'o';
        char ch[] = str.toCharArray();
        int a = 0;
        for (char c : ch) {
            if (c == find) a++;
        }
        System.out.println(a + "\t" + str.replace("is", " is"));
    }

}