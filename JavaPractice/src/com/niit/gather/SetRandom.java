package com.niit.gather;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;
//编写一个程序，获取10个1-20之间的随机数，要求随机数不能重复，并在控制台输出

public class SetRandom {
    public static void main(String[] args) {
//        创建Set集合对象
        Set<Integer> set = new HashSet<Integer>();
//        创建随机数对象
        Random r = new Random();
//        判断集合长度是否小于10
        while (set.size() < 10) {
//            产生随机数
            int number = r.nextInt(20) + 1;
            set.add(number);
        }
//        遍历集合
        for (Integer i : set) {
            System.out.println(set);
        }
    }


}
