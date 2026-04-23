package com.niit.gather;

import java.util.Comparator;
import java.util.TreeSet;

public class AddressBookTest {
    public static void main(String[] args) {
        AddressBook1 address1 = new AddressBook1("bellc", 8000);
        AddressBook1 address2 = new AddressBook1("bellf", 6000);
        AddressBook1 address3 = new AddressBook1("bellr", 5600);
        AddressBook1 address4 = new AddressBook1("bella", 7500);
//        自然排序
//        Set<AddressBook> treeSet = new TreeSet<>();
//        比较器排序
//        创建集合对象
        TreeSet<AddressBook1> treeSet = new TreeSet<>(new Comparator<AddressBook1>(){
            @Override
        public int compare(AddressBook1 o1, AddressBook1 o2) {
                int num = o1.getPhone() - o2.getPhone();
                int num1 = num == 0 ? o1.getName().compareTo(o2.getName()) : num;
                return num1;
            }
        });

        treeSet.add(address1);
        treeSet.add(address2);
        treeSet.add(address3);
        treeSet.add(address4);
        System.out.println(treeSet);


    }

}
