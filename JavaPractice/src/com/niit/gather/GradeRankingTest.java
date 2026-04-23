package com.niit.gather;

import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;
/*
需求:用TreeSet集合存储多个学生信息(姓名，语文成绩，数学成绩)，并遍历该集合
        要求:按照总分从高到低出现
*/

public class GradeRankingTest {
    public static void main(String[] args) {
//        创建学生类对象
        GradeRanking gradeRanking1 = new GradeRanking("张三", 98, 90);
        GradeRanking gradeRanking2 = new GradeRanking("李四", 96, 89);
        GradeRanking gradeRanking3 = new GradeRanking("王五", 97, 90);
        GradeRanking gradeRanking4 = new GradeRanking("赵六", 95, 90);
        GradeRanking gradeRanking5 = new GradeRanking("刘七", 95, 90);
        //创建TreeSet集合对象，通过比较器排序进行排序
        Set<GradeRanking> ts = new TreeSet<>(new Comparator<GradeRanking>() {
            @Override
            public int compare(GradeRanking o1, GradeRanking o2) {
//                主要条件
                int num = o2.getSum() - o1.getSum();
//                次要条件
                int num1 = num == 0 ? o1.getChinese() - o2.getChinese() : num;
                int num2 = num1 == 0 ? o1.getName().compareTo(o2.getName()) : num1;
                return num2;
            }
        });
//        把学生类添加到集合
        ts.add(gradeRanking1);
        ts.add(gradeRanking2);
        ts.add(gradeRanking3);
        ts.add(gradeRanking4);
        ts.add(gradeRanking5);
        System.out.println(ts);
    }
}
