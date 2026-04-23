package com.niit.polymorphism.army;

public class OfficerTest {
    public static void main(String[] args) {
        Infantry infantry = new Infantry("步兵");
        Officer(infantry);
        Cavalry cavalry=new Cavalry("骑兵");
        Officer(cavalry);
        Artillery artillery=new Artillery("炮兵");
        Officer(artillery);

    }
    public static void Officer(Army a){
        a.Attack();
    }
}
