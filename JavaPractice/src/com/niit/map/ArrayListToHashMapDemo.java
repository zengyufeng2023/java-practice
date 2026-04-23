package com.niit.map;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;

public class ArrayListToHashMapDemo {
    public static void main(String[] args) {
//        创建HashMap集合
        HashMap<String, ArrayList<String>> list = new HashMap<>();

//        创建ArrayList集合，并添加元素
        ArrayList<String> sgyy = new ArrayList<>();
        sgyy.add("诸葛亮");
        sgyy.add("赵云");
//        把Arraylist作为元素添加到HashMap集合
        list.put("三国演义", sgyy);

        ArrayList<String> xyj = new ArrayList<>();
        xyj.add("唐僧");
        xyj.add("孙悟空");
        list.put("西游记", xyj);

        ArrayList<String> shz = new ArrayList<>();
        shz.add("武松");
        shz.add("鲁智深");
        list.put("水浒传", shz);

//        遍历HashMap集合
        Set<String> keySet = list.keySet();
        for (String key : keySet) {
            System.out.println(key);
            ArrayList<String> value = list.get(key);
            for (String s : value) {
                System.out.println("\t" + s);
            }
        }

    }
}
