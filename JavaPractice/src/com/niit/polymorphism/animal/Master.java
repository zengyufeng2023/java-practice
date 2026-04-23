package com.niit.polymorphism.animal;

public class Master {

    private String name;//养动物的人

    public Master(String name) {
        super();
        this.name = name;
    }

    public Master() {
        super();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Master [name=" + name + "]";
    }

    public void feet(Pet pet, Food food) {
        System.out.println(this.getName() + "正在喂" + pet.getAnimalName() + "吃" + food.getFoodName());
        if (pet.eat(food)) {
            System.out.println(pet.getAnimalName() + "正在吃" + food.getFoodName());

        } else {
            System.out.println(pet.getAnimalName() + "不喜欢吃" + food.getFoodName());
        }

    }
}
