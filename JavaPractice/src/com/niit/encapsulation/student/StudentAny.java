package com.niit.encapsulation.student;

public class StudentAny {

    private String name;
    private int age;

    //
//    public StudentAny() {
//		super();
//	}
    public StudentAny(String name, int age) {
        super();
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


    public void Introduce() {
        String gender = "男";
        String major = "Android";
        System.out.println("姓名:" + name + "  " + "性别:" + gender + "  " + "年龄:" + age + "  " + "专业:" + major);

    }

}
