package com.niit.polymorphism;


interface IFlying {
    void flying();
}


interface ISwimming {
    void swimming();
}

interface IRunning {
    void running();

    void swimming();

    void flying();
}

class Animal {
    public String name;
    public int age;

    public Animal(String name, int age) {
        super();
        this.name = name;
        this.age = age;
    }

}

class Dog extends Animal implements ISwimming, IRunning {

    public Dog(String name, int age) {
        super(name, age);
    }

    @Override
    public void running() {
        System.out.println(name + "正在跑");

    }

    @Override
    public void swimming() {
        System.out.println(name + "正在游泳");

    }

    @Override
    public void flying() {
        // TODO Auto-generated method stub

    }

}

class Bird extends Animal implements IFlying, IRunning {

    public Bird(String name, int age) {
        super(name, age);
        // TODO Auto-generated constructor stub
    }

    @Override
    public void running() {
        System.out.println(name + "正在跑");

    }

    @Override
    public void flying() {
        System.out.println(name + "正在飞");
    }

    @Override
    public void swimming() {
        // TODO Auto-generated method stub

    }


}

public class InterfaceTest {

    public void walk(IRunning iRunning) {
        iRunning.running();
        iRunning.swimming();
        iRunning.flying();

    }

    public static void main(String[] args) {
        Dog dog = new Dog("hello", 10);
        dog.running();
        dog.swimming();
        Bird bird = new Bird("hello1", 50);
        bird.running();
        bird.flying();

    }

}


