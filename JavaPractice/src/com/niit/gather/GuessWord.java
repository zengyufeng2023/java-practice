package com.niit.gather;
/*编写一个程序，模拟一个简单的单词游戏。程序从一个预定义的单词列表中选择一个单词，并将其存储在一个ArrayList中。然后，程序提示用户输入一个字母，
  如果该字母出现在单词中，将其插入到ArrayList中相应的位置，否则计数器加一。当用户猜出整个单词或者计数器达到指定次数时，游戏结束并显示结果。*/

import java.util.Random;
import java.util.Scanner;

public class GuessWord {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random r = new Random();
        String[] words = {"scanner", "random", "calendar", "arrays", "date"};
        char game;
        do {
            int length = r.nextInt(words.length);
            String word = words[length];
            StringBuilder guess = new StringBuilder();
            guess.append("*".repeat(word.length()));
            int yes = 0, no = 0;
            while (yes < word.length() && no < 3) {
                System.out.println("猜单词：" + guess);
                System.out.print("请输入一个字母：");
                char letter = input.next().charAt(0);
                if (guess.indexOf(String.valueOf(letter)) >= 0)
                    System.out.println("字母 " + letter + " 在单词中");
                else if (word.indexOf(letter) < 0) {
                    System.out.println("字母 " + letter + " 不在单词中");
                    no++;
                } else {
                    int index = word.indexOf(letter);
                    while (index >= 0) {
                        guess.setCharAt(index, letter);
                        yes++;
                        index = word.indexOf(letter, index + 1);
                    }
                }

            }
            System.out.println("单词是：" + word);
            System.out.println("你猜错了 " + no + " 次");
            System.out.print("是否继续游戏（Y / N）：");
            game = input.next().charAt(0);
        } while (game == 'Y');

    }
}

