package com.niit.session18;

import java.util.LinkedList;
import java.util.List;

public class LinkedListDemo {
	public static void main(String[] args) {
		List<String> linkedList = new LinkedList<String>();
//		LinkedList通过链表实现，插入和删除性能高
		linkedList.add("Cat");
		linkedList.add("Dog");
		System.out.println(linkedList);
//		删除第一个元素
		linkedList.remove(0);
		System.out.println(linkedList);
//		随机访问效率较低
//		获取第一个元素
		System.out.println(linkedList.get(0));
	}

}
