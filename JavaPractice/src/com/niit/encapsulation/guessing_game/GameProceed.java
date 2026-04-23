package com.niit.encapsulation.guessing_game;

import java.util.Scanner;

public class GameProceed {
    public void show() {
        Scanner sc = new Scanner(System.in);
        System.out.println("要开始吗?(y/n)");
        String Whether = sc.nextLine();
        if (Whether == "y") {
            while (true) {


            }
        } else {
            System.out.println("结束游戏！");
            System.exit(0);
        }
    }


}
