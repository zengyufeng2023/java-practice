package com.niit.polymorphism.animal;

public class Food {
    private String foodName;//食物名称

    public Food(String foodName) {
        super();
        this.foodName = foodName;
    }

    public String getFoodName() {
        return foodName;
    }

    public void setFoodName(String foodName) {
        this.foodName = foodName;
    }

    @Override
    public String toString() {
        return "Food [foodName=" + foodName + "]";
    }
}