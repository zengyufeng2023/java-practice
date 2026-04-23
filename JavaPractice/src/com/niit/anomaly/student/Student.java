package com.niit.anomaly.student;
/*  定义一个姓名长度小于2的异常，定义message属性，对应姓名长度不能小于2，重写getMessage()方法
2）  定义一个学生类，添加属性：姓名，年龄，添加set,get方法，其中要求设置姓名方法如果名字长度小于2就抛出异常且不赋值。
3）  写一个测试类，创建学生对象，控制台输入年龄、姓名（使用捕获异常处理），最后输出学生的信息*/
public class Student {
    private String name;
    private int age;

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}
