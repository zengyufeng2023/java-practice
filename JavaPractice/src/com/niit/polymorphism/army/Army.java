package com.niit.polymorphism.army;

public class Army {
    private String name;

    public Army(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    public void Attack(){
        System.out.println(name + "上战场打仗");
    }
}
