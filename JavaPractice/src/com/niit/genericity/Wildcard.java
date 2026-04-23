package com.niit.genericity;

import java.util.ArrayList;
import java.util.List;

public class Wildcard {
    public static void main(String[] args) {
//        类型通配符:<?>
        List<?> list1 = new ArrayList<Object>();
        List<?> list2 = new ArrayList<Number>();
        List<?> list3 = new ArrayList<Integer>();
//      类型通配符上限:<? extends类型>
        List<? extends Number> list5 = new ArrayList<Number>();
        List<? extends Number> list6 = new ArrayList<Integer>();
//      类型通配符下限:<? super类型>
        List<? super Number> list7 = new ArrayList<Object>();
        List<? super Number> list8 = new ArrayList<Number>();


    }
}
