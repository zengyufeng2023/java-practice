package com.niit.gather;

import java.util.Comparator;

public class GradeRanking  {
    private String name;
    private int chinese;
    private int math;

    public GradeRanking(String name, int chinese, int math) {
        this.name = name;
        this.chinese = chinese;
        this.math = math;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getChinese() {
        return chinese;
    }

    public void setChinese(int chinese) {
        this.chinese = chinese;
    }

    public int getMath() {
        return math;
    }

    public void setMath(int math) {
        this.math = math;
    }

    @Override
    public String toString() {
        return "GradeRanking{" +
                "name='" + name + '\'' +
                ", chinese=" + chinese +
                ", math=" + math +
                ", sum=" + getSum() +'}';
    }

    public int getSum() {
        return this.chinese + this.math;
    }

}
