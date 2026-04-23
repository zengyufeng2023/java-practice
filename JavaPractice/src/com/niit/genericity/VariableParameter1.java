package com.niit.genericity;


import java.util.Set;

public class VariableParameter1 {
    public static void main(String[] args) {
       /* Arrays工具类中有一个静态方法:
        public static <T> List<T> asList(T... a):返回由指定数组支持的固定大小的列表返回的集合不能做增册!操作。可以做修改操作
        List接口中有一个静态方法:
        public static <E> List<E> of(E... elements):返回包含任意数量元素的不可变列表返回的集合不能做增删改操作
        Set接口中有一个静态方法:
        public static <E> Set<E> of(E... elements):返回一个包含任意数量元素的不可变集合在给元素的时候,不能给重复的元素
        返回的集合不能做增删操作。没有修改的方法*/

//        public static <E> Set<E> of (E... elements)，返回一个包含任意数量元素的不可变集合
        Set<String> set = Set.of("hello", "world", "java", "bella");

        System.out.println(set);
    }


}
