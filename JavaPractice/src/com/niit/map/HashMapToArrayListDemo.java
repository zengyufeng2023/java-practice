package com.niit.map;
/*1:创建ArrayList集合
  2:创建HashMap集合，并添加键值对元素
  3:把HashMap作为元素添加到ArrayList集合
  4:遍历Arraylist集合*/


import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;

public class HashMapToArrayListDemo {
    public static void main(String[] args) {
//    创建ArrayList集合
        ArrayList<HashMap<String, String>> array = new ArrayList<>();
//        创建HashMap集合,并添加键值对元素
        HashMap<String, String> map1 = new HashMap<>();
        map1.put("孙策", "大乔");
        map1.put("周瑜", "小乔");
//        把HashMap作为元素添加到ArrayList集合
        array.add(map1);

        HashMap<String, String> map2 = new HashMap<>();
        map2.put("郭靖", "黄蓉");
        map2.put("杨过", "小龙女");
        array.add(map2);

        HashMap<String, String> map3 = new HashMap<>();
        map3.put("令狐冲", "任盈盈");
        map3.put("林平之", "岳灵珊");
        array.add(map3);

//        遍历ArrayList集合
        for (HashMap<String, String> map : array) {
            Set<String> keySet = map.keySet();
            for (String key : keySet) {
                String value = map.get(key);
                System.out.println(key + "," + value);
            }
        }
    }
}
