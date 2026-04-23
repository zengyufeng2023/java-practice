package com.niit.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
/*需求:
        ArrayList存储学生对象，使用collections对Arraylist进行排序要求:按照年龄从小到大排序，年龄相同时，按照姓名的字母顺序排序
    思路:
        1 :定义学生类
        2:创建ArrayList集合对象
        3:创建学生对象
        4:把学生添加到集合
        5:使用collectons对ArrayList集合排序
        6:打印toString*/

public class StudentTest {
    public static void main(String[] args) {
        ArrayList<Student> array = new ArrayList<>();
//        创建学生对象
        Student student1 = new Student("张三", 25);
        Student student2 = new Student("李四", 21);
        Student student3 = new Student("王五", 27);
        Student student4 = new Student("赵六", 23);
//        把学生添加到集合
        array.add(student1);
        array.add(student2);
        array.add(student3);
        array.add(student4);

//        使用collectons对ArrayList集合排序
        Collections.sort(array, new Comparator<Student>() {
            @Override
            public int compare(Student o1, Student o2) {
                int num = o1.getAge() - o2.getAge();
                int num1 = num == 0 ? o1.getName().compareTo(o2.getName()) : num;
                return num1;
            }
        });

        System.out.println(array);
    }
}
