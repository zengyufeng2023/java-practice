package com.niit.polymorphism.animal;


public class Dog  extends Pet{

    public Dog(String animalName) {
        super(animalName);
        // TODO Auto-generated constructor stub
    }

    @Override
    public boolean eat(Food food) {
        // TODO Auto-generated method stub
        if (food.getFoodName().indexOf("骨头")==-1) {

            return false;
        }else {
            return true;
        }

    }

}
