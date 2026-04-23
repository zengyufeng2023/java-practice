package com.niit.polymorphism.army;
//步兵
public class Infantry extends Army {
    public Infantry(String name) {
        super(name);
    }

    @Override
    public void Attack() {
        System.out.println(getName()+"上战场打仗");
    }
}
