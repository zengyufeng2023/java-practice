package com.niit.polymorphism.animal;
/*有一个主人（Master类），他养了两只宠物（Pet类），一只宠物是狗（Dog类），名字叫“旺财”，
另一只宠物是猫（Cat类），名字叫“小花”，现在有两种食物（Food类），分别是骨头（Bone）和鱼（Fish）。
主人分别给两只宠物喂食物，两只宠物厌食，
狗只吃骨头（如果主人为够吃别的食物，就显示“狗不吃某某食物”）；猫只吃鱼（如果主人为猫吃别的食物，就显示“猫不吃某某食物”）*/

public class Test {

    public static void main(String[] args) {
        //主人
        Master master=new Master("小明");
        //宠物
        Dog dog = new Dog("旺财");
        Cat cat = new Cat("小花");
        //食物
        Food food=new Bone("鸡骨头");
        //主人分别给两个宠物喂食
        master.feet(dog, food);
        System.out.println("--------------");
        master.feet(cat, food);
    }

}
