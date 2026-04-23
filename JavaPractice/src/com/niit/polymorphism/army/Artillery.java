package com.niit.polymorphism.army;
//炮兵
public class Artillery extends Army {
    public Artillery(String name) {
        super(name);
    }

    @Override
    public void Attack() {
        System.out.println(getName()+"上战场打仗");
    }
}
