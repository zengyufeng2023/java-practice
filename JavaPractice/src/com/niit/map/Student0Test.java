package com.niit.map;

import com.niit.anomaly.student.Student;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Student0Test {
    public static void main(String[] args) {
//        创建学生对象
        Student0 student1 = new Student0("张三", 20);
        Student0 student2 = new Student0("李四", 21);
        Student0 student3 = new Student0("王五", 22);
        Student0 student4 = new Student0("赵六", 23);
//        创建HashMap集合对象
        HashMap<Integer, Student0> map = new HashMap<>();
//        添加键值对,把学生添加到集合
        map.put(1, student1);
        map.put(2, student2);
        map.put(3, student3);
        map.put(4, student4);
//        方式1：键找值
        Set<Integer> keySet = map.keySet();
        for (Integer key : keySet) {
            Student0 value = map.get(key);
            System.out.println("HashMap{" +
                    "name='" + value.getName() + '\'' +
                    ", age=" + value.getAge() +
                    '}');

        }
        System.out.println("--------------------------------");
//      键值对象找键和值
        Set<Map.Entry<Integer, Student0>> entrySet = map.entrySet();
        for (Map.Entry<Integer,Student0>me:entrySet){
            Integer key = me.getKey();
            Student0 value = me.getValue();
            System.out.println("HashMap{" +
                    "name='" + value.getName() + '\'' +
                    ", age=" + value.getAge() +
                    '}');
        }

    }
}
