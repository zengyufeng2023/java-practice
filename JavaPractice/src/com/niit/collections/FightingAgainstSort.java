package com.niit.collections;
/*需求:
        通过程序实现斗地主过程中的洗牌，发牌和看牌。要求:对牌进行排序
   思路:
        1:创建HashMap，键是编号，值是牌
        2:创建ArrayList，存储编号
        3:创建花色数组和点数数组
        4:从0开始往HashMap里面存储编号，并存储对应的牌。同时往ArrayList里面存储编号
        5:洗牌(洗的是编号)，用collections的shuffle()方法实现
        6:发牌(发的也是编号，为了保证编号是排序的，创建TreeSet集合接收)
        7:定义方法看牌(遍历TreeSet集合，获取编号，到HashMap集合找对应的牌)
        8:调用看牌方法*/

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.TreeSet;

public class FightingAgainstSort {
    public static void main(String[] args) {
//        创建HashMap，键是编号，值是牌
        HashMap<Integer, String> hashMap = new HashMap<>();
//        创建ArrayList，存储编号
        ArrayList<Integer> array = new ArrayList<>();

//        创建花色数组和点数数组
        String[] colors = {"♠", "♣", "♥", "♦"};
        String[] numbers = {"3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K", "A","2"};

//        从0开始往HashMap里面存储编号，并存储对应的牌。同时往ArrayList里面存储编号
        int index = 0;
        for (String number : numbers) {
            for (String color : colors) {
                hashMap.put(index, color + number);
                array.add(index);
                index++;
            }
        }
        hashMap.put(index, "小王");
        array.add(index);
        index++;
        hashMap.put(index, "大王");
        array.add(index);


//        洗牌(洗的是编号)，用collections的shuffle()方法实现
        Collections.shuffle(array);

//        发牌(发的也是编号，为了保证编号是排序的，创建TreeSet集合接收)
        TreeSet<Integer> zsSet = new TreeSet<>();
        TreeSet<Integer> lsSet = new TreeSet<>();
        TreeSet<Integer> wwSet = new TreeSet<>();
        TreeSet<Integer> dpSet = new TreeSet<>();
        for (int i = 0; i < array.size(); i++) {
            int x = array.get(i);
            if (i >= array.size() - 3) {
                dpSet.add(x);
            } else if (i % 3 == 0) {
                zsSet.add(x);
            } else if (i % 3 == 1) {
                lsSet.add(x);
            } else if (i % 3 == 2) {
                wwSet.add(x);
            }
        }

//        调用看牌方法
        lookPoker("张三", zsSet, hashMap);
        lookPoker("李四", lsSet, hashMap);
        lookPoker("王五", wwSet, hashMap);
        lookPoker("底牌", dpSet, hashMap);
    }

    //    定义方法看牌(遍历TreeSet集合，获取编号，到HashMap集合找对应的牌)
    public static void lookPoker(String name, TreeSet<Integer> treeSet, HashMap<Integer, String> hashMap) {
        System.out.print(name + "的牌是：");
        for (Integer key : treeSet) {
            String poker = hashMap.get(key);
            System.out.print(poker + " ");
        }
        System.out.println();
    }

}
