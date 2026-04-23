package com.niit.genericity.student;
/*编写一个学校School泛型类和一个班级Class泛型类，编写一个学生Student普通类。
  三个类之间的关系是：学校里有多个班级，班级里有多个学生。使用泛型类嵌套泛型类的方式实现以上场景。*/
public class Students {
    private String name;
    private int age;
    private int id;

    public Students(String name, int age, int id) {
        this.name = name;
        this.age = age;
        this.id = id;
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

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", id=" + id +
                '}';
    }
}
