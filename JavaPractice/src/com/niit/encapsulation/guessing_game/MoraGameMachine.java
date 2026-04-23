package com.niit.encapsulation.guessing_game;

import java.util.Random;

public class MoraGameMachine {
    private int mora;// 拳头属性（1石头，2剪刀，3布）
    private int score = 0;// 机器的初始积分为0

    public MoraGameMachine() {
        super();
    }

    public int getMora() {
        setMora();
        return mora;
    }

    public void setMora() {
        this.mora = this.machineCreateMore();// 通过调用方法随机生成
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    // 随机产生1、2、3三个数，分别代表石头、剪刀、布
    public int machineCreateMore() {
        Random r = new Random();
        int num;
        num = r.nextInt(3) + 1;
        toMore(num);
        return num;
    }

    // 将随机生成的值转换为对应的拳头属性并进行输出
    public void toMore(int num) {
        switch (num) {
            case 1:
                System.out.println("机器：我方出的是剪刀！");
                break;
            case 2:
                System.out.println("机器：我方出的是石头！");
                break;
            case 3:
                System.out.println("机器：我方出的是布！");
                break;
        }
    }

}
