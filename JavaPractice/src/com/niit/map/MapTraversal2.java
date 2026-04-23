package com.niit.map;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class MapTraversal2 {
    public static void main(String[] args) {
//        创建集合对象
        HashMap<String, String> map = new HashMap<>();
//       put(K_key,y vaLue):添加元素
        map.put("张无忌", "赵敏");
        map.put("郭靖", "黄蓉");
        map.put("杨过", "小龙女");
//        获取所有键值对对象的集合
        Set<Map.Entry<String, String>> entrySet = map.entrySet();

//        遍历键值对对象的集合，得到每一个键值对对象
        for (Map.Entry<String, String> me : entrySet) {
//            根据键值对对象获取键和值
            String key = me.getKey();
            String value = me.getValue();
            System.out.println(key + "," + value);
        }
    }
}
