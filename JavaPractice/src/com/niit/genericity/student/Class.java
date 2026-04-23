package com.niit.genericity.student;

public class Class<T> {
    T[] array;

    public Class(T[] array) {
        this.array = array;
    }

    public T[] getArray() {
        return array;
    }

    public void setArray(T[] array) {
        this.array = array;
    }
}
