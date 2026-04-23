package com.niit.session17.set;

import java.util.Set;
import java.util.TreeSet;

public class TreeSetDemo {
	public static void main(String[] args) {
//		TreeSet会对存进来的元素进行排序
		Set<Integer> treeSet = new TreeSet<Integer>();
		treeSet.add(32);
		treeSet.add(11);
		treeSet.add(21);
		treeSet.add(41);
//		set接口的实现类，如果添加了重复的元素会只保留一个（去重效果）
		treeSet.add(556);
		treeSet.add(556);
		treeSet.add(556);
		treeSet.add(556);
		treeSet.add(556);
		System.out.println(treeSet);
	}

}
