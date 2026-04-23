package com.niit.polymorphism.animal;

public abstract class Pet {

    private String animalName;//动物名

    public Pet(String animalName) {
        super();
        this.animalName = animalName;
    }

    public String getAnimalName() {
        return animalName;
    }

    public void setAnimalName(String animalName) {
        this.animalName = animalName;
    }

    @Override
    public String toString() {
        return "Pet [animalName=" + animalName + "]";
    }

    public abstract boolean eat(Food food);

}
