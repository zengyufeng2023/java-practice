package com.niit.map;
/*需求:键盘录入一个字符串，要求统计字符串中每个字符串出现的次数。
        举例:键盘录入“aababcabcdabcde"
        在控制台输出:“a(5)b(4)c(3)d(2)e(1)"
    思路:
        1.键盘录入一个字符串
        2.创建HashMap集合，键是Character，值是Integer
        3.遍历字符串，得到每一个字符
        4.拿得到的每一个字符作为键到HashMap集合中去找对应的值，看其返回值
            如果返回值是nul:说明该字符在HashMap集合中不存在，就把该字符作为键，1作为值存储
            如果返回值不是null:说明该字符在HashMap集合中存在，把该值加1，然后重新存储该字符和对应的值*/

import java.security.Key;
import java.util.HashMap;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeMap;

public class SubcharacterNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个字符串");
        String line = sc.nextLine();

//        创建HashMap集合，键是Character，值是Integer
//        HashMap<Character, Integer> map = new HashMap<>();
        TreeMap<Character, Integer> map = new TreeMap<>();
//        遍历字符串，得到每一个字符
        for (int i = 0; i < line.length(); i++) {
            char ch = line.charAt(i);
//            拿得到的每一个字符作为键到HashMap集合中去找对应的值，看其返回值
            Integer value = map.get(ch);
            if (value == null) {
//                如果返回值是nul:说明该字符在HashMap集合中不存在，就把该字符作为键，1作为值存储
                map.put(ch, 1);
            } else {
//                如果返回值不是null:说明该字符在HashMap集合中存在，把该值加1，然后重新存储该字符和对应的值
                value++;
                map.put(ch, value);
            }
        }

//       遍历HashMap集合，得到键和值，按照要求进行拼接
        StringBuilder sb = new StringBuilder();
        Set<Character> keySet = map.keySet();
        for (Character key : keySet) {
            Integer value = map.get(key);
            sb.append(key).append("(").append(value).append(")");
        }
        String s = sb.toString();
        System.out.println(s);
    }
}
