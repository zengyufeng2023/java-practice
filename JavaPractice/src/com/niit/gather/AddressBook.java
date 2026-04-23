package com.niit.gather;

/*编写一个程序，模拟一个简单的地址簿。要求用户输入姓名和电话号码，
 将其存储在一个TreeSet中，并按照姓名的字典序进行排序。然后，程序应该能够根据姓名或电话号码查询指定的联系人信息。*/

public class AddressBook implements Comparable<AddressBook> {
    private String name;
    private int phone;

    public AddressBook(String name, int phone) {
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

    @Override
    public int compareTo(AddressBook o) {
        return this.name.compareTo(o.name);
    }
}
