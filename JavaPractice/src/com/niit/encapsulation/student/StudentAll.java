package com.niit.encapsulation.student;

public class StudentAll {


    private String name;
    private String gender;
    private int age;
    private String major;
//	public StudentAll() {
//		super();
//	}

    public StudentAll(String name, String gender, int age, String major) {
        super();
        this.name = name;
        this.gender = gender;
        this.age = age;
        this.major = major;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public void Introduce() {
        System.out.println("姓名:" + name + "  " + "性别:" + gender + "  " + "年龄:" + age + "  " + "专业:" + major);

    }

}

