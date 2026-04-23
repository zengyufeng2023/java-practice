package com.niit.gather;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;

public class SortBy5Numbers {
    public static void main(String[] args) {
        List<String> list = new ArrayList<String>();
        list.add("1");
        list.add("5");
        list.add("3");
        list.add("3");
        list.add("4");
//        将集合中的元素去重并排序
        TreeSet<String> treeSet = new TreeSet<String>(list);
        System.out.println(treeSet);
    }
}
