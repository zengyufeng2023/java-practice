package com.niit.genericity.interface1;

public class GenericImpl<T> implements Interface<T>  {

    @Override
    public void show(T t) {
        System.out.println(t);
    }
}
