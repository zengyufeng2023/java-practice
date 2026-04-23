package com.niit.collections;
/*需求:
        通过程序实现斗地主过程中的洗牌，发牌和看牌
   思路：
        1:创建一个牌盒，也就是定义一个集合对象，用ArrayList集合实现
        2:往牌盒里面装牌
        3:洗牌，也就是把牌打撒，用collections的shuffle()方法实现
        4:发牌，也就是遍历集合,给三个玩家发牌
        5:看牌，也就是三个玩家分别遍历自己的牌*/

import java.util.ArrayList;
import java.util.Collections;

public class FightingAgainst {
    public static void main(String[] args) {
//        创建一个牌盒，也就是定义一个集合对象，用ArrayList集合实现
        ArrayList<String> array = new ArrayList<>();
//        定义花色
        String[] colors = {"♠", "♣", "♥", "♦"};
//        定义点数数组
        String[] numbers = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K", "A"};
        for (String color : colors) {
            for (String number : numbers) {
                array.add(color + number);
            }
        }
        array.add("大王");
        array.add("小王");

//        洗牌，也就是把牌打撒，用collections的shuffle()方法实现
        Collections.shuffle(array);

//        发牌，也就是遍历集合,给三个玩家发牌
        ArrayList<String> zsarray = new ArrayList<>();
        ArrayList<String> lsarray = new ArrayList<>();
        ArrayList<String> wwarray = new ArrayList<>();
        ArrayList<String> dparray = new ArrayList<>();

        for (int i = 0; i < array.size(); i++) {
            String poker = array.get(i);
            if (i >= array.size() - 3) {
                dparray.add(poker);
            } else if (i % 3 == 0) {
                zsarray.add(poker);
            } else if (i % 3 == 1) {
                lsarray.add(poker);
            } else if (i % 3 == 2) {
                wwarray.add(poker);
            }
        }
//        看牌，也就是三个玩家分别遍历自己的牌
        lookPoker("张三", zsarray);
        lookPoker("李四", lsarray);
        lookPoker("王五", wwarray);
        lookPoker("底牌", dparray);

    }

    public static void lookPoker(String name, ArrayList<String> array) {
        System.out.print(name + "的牌是：");
        for (String poker : array) {
            System.out.print(poker + " ");
        }
        System.out.println();
    }
}
