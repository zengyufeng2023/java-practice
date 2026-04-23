package com.niit.gather;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


/*有一个List集合，其中元素是String类型的整数字符串，需要对其进行以下操作：
        1、将集合中的每个字符串转换为整数并求和，输出结果。
        2、将集合中的元素去重并按照字典序从小到大排序，输出结果。
        3、统计集合中每个字符串的出现次数，并输出出现次数最多的字符串以及出现次数。
        要求使用Java集合框架中的API完成以上操作。*/
public class List0 {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("1");
        list.add("2");
        list.add("3");
        list.add("1");
        list.add("2");
        list.add("4");
//        String[] arr = list.toArray(new String[list.size()]);
        int[] array = Arrays.stream(list.toArray(new String[list.size()])).mapToInt(Integer::parseInt).toArray();
        int sum=0;
        System.out.println("将列表转化为整型数组：");
        for (int i = 0; i < array.length; i++){
            System.out.print(array[i] + "  ");
            sum+=array[i];
        }
        System.out.println("\nsum = "+sum);

    }
}
