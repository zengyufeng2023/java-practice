package com.niit.genericity.interface1;

public class GenericTest {
    public static void main(String[] args) {
        GenericImpl<String> gc1 = new GenericImpl<>();
        gc1.show("Bella");
        GenericImpl<Integer> gc2 = new GenericImpl<>();
        gc2.show(30);

    }
}
