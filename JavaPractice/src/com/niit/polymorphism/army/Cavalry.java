package com.niit.polymorphism.army;
//骑兵
public class Cavalry extends Army {
    public Cavalry(String name) {
        super(name);
    }

    @Override
    public void Attack() {
        System.out.println(getName()+"上战场打仗");
    }
}
