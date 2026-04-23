package com.niit.polymorphism.animal;

public class Cat extends Pet{

    public Cat(String animalName) {
        super(animalName);
        // TODO Auto-generated constructor stub
    }

    @Override
    public boolean eat(Food food) {
        // TODO Auto-generated method stub
        if (food.getFoodName().indexOf("鱼")==-1) {

            return false;
        }else {
            return true;
        }
    }
}