package com.niit.cycle_control;

public class Eat {
    /*
     * 在马克思手稿中有一道趣味的数学问题：一共有30个人，可能包括男人，女人和小孩。他们在一家饭馆吃饭共花了50先令，
     * 其中每个男人花3先令，每个女人花2先令，每个小孩花1先令。请问男人、女人和小孩各几人？请编写一个程序来计算。
     */
    public static void main(String[] args) {
        System.out.println("男人" + "\t" + "女人" + "\t" + "小孩");
        for (int man = 0; man <= 10; man++) {
            for (int woman = 0; woman <= 15; woman++) {
                int kid = 30 - man - woman;
                if (3 * man + 2 * woman + kid == 50) System.out.println(man + "\t" + woman + "\t" + kid);
            }
        }


    }
}


