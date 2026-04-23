package com.niit.gather;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class DeleteString {
    /* 编写一个程序，使用ArrayList存储一组字符串，并将其中所有包含特定子串的字符串删除。
     例如，如果指定的子串是"abc"，则应该删除所有包含"abc"的字符串。*/
    public static void main(String[] args) {
        ArrayList<String> arrayList = new ArrayList<String>();
        arrayList.add("abcd");
        arrayList.add("abdwyb");
        arrayList.add("xiaoabqianga");
        arrayList.add("laiababcfu");
        arrayList.add("wangcai");
        arrayList.add("oye");
//       遍历集合
//       迭代器
        Iterator<String> array = arrayList.iterator();
        while (array.hasNext()) {
            String s = array.next();
//           判断是否存在"abc"
            int result = s.indexOf("abc");
//           如若不存在则返回-1
            if (result != -1) {
                s = s.replace(s, "");
//             将存在"abc"子串的字符串删除后，读取下一个
                s = array.next();
            }
            System.out.println(s);

        }

    }

}
