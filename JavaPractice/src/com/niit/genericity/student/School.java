package com.niit.genericity.student;

public class School<T> {
    T[] array;

    public School(T[] array) {
        this.array = array;
    }

    public T[] getArray() {
        return array;
    }

    public void setArray(T[] array) {
        this.array = array;
    }
}
