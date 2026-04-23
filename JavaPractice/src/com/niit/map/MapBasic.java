package com.niit.map;

import java.util.HashMap;

public class MapBasic {
    public static void main(String[] args) {
//        创建集合对象
        HashMap<String, String> map = new HashMap<String, String>();
        map.put("1001", "张三");
        map.put("1001", "李四");
        map.put("1001", "王五");
        map.put("1001", "赵六");
        System.out.println(map);
    }
}
