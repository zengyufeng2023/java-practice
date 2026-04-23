package com.niit.gather;

/*编写一个程序，模拟一个简单的地址簿。要求用户输入姓名和电话号码，
 将其存储在一个TreeSet中，并按照姓名的字典序进行排序。然后，程序应该能够根据姓名或电话号码查询指定的联系人信息。*/

import java.util.Comparator;

public class AddressBook1 {
    private String name;
    private int phone;

    public AddressBook1(String name, int phone) {
        this.name = name;
        this.phone = phone;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPhone() {
        return phone;
    }

    public void setPhone(int phone) {

        this.phone = phone;
    }

    @Override
    public String toString() {
        return "AddressBook{" + "name='" + name + '\'' + ", phone=" + phone + '}';
    }
//    class AddressBookComparator implements Comparator<AddressBook1> {
//        @Override
//        public int compare(AddressBook1 o1, AddressBook1 o2) {
//            int num = o1.getPhone() - o2.getPhone();
//            int num1 = num == 0 ? o1.getName().compareTo(o2.getName()) : num;
//            return num1;
//        }
//    }

}
