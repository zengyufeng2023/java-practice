package com.niit.inner_class;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Sort {
    /*给定一个字符串数组，按照每个字符串的长度进行从小到大的排序
    {"abc", "yb", "xiaoqianga", "laifu","wangcai", "oye" }
    要求：使用匿名内部类创建比较器
    提示：使用Comparator接口*/
    public static void main(String[] args) {
        List<String> listTest = Arrays.asList("abc", "yb", "xiaoqianga", "laifu", "wangcai", "oye");
        listTest.sort(new Comparator<String>() {
            @Override
            public int compare(String o1, String o2) {
                if (o1.length() < o2.length()) {

                    //这里注意，比较o1与o2的大小，若o1 大于 o2 默认会返回 1
                    //但是sort排序，默认的是升序排序，所以重写的时候将值改写返回-1，就会变成倒叙排序
                    return -1;
                } else if (o1.length() == o2.length()) {
                    return 0;
                } else if (o1.length() > o2.length()) {
                    return 1;
                }
                return 0;
            }
        });
        System.out.println(listTest);
    }
}
