package com.niit.map;

import java.util.HashMap;
import java.util.Set;
/*
需求:
        创建一个HashMap集合，键是学生对象(Student)，值是居住地(String)。存储多个键值对元素，并遍历。
        要求保证键的唯一性如果学生对象的成员变量值相同，我们就认为是同一个对象
   思路:
        1:定义学生类
        2:创建HashMap集合对象3:创建学生对象
        4:把学生添加到集合
        5:遍历集合
        6:在学生类中重写两个方法
        hashCode()
        equals()
*/

public class Student1Test {
    public static void main(String[] args) {
//        创建HashMap集合对象
        HashMap<Student1, String> hm = new HashMap<>();
//        创建学生对象
        Student1 student1 = new Student1("张三", 20);
        Student1 student2 = new Student1("李四", 21);
        Student1 student3 = new Student1("王五", 22);
        Student1 student4 = new Student1("赵六", 23);
        Student1 student5 = new Student1("赵六", 23);
//        把学生添加到集合
        hm.put(student1, "西安");
        hm.put(student2, "武汉");
        hm.put(student3, "郑州");
        hm.put(student4, "北京");
        hm.put(student5, "天津");
        Set<Student1> keySet = hm.keySet();
//        遍历集合
        for (Student1 key : keySet) {
            String value = hm.get(key);
            System.out.println("HashMap{" +
                    "name='" + key.getName() + '\'' +
                    ", age=" + key.getAge() + ", address=" + value +
                    '}');
        }

    }
}
