package com.niit.session18;

import java.util.ArrayList;
import java.util.Collections;

public class CollectionUtil {
	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<Integer>();
		list.add(1);
		list.add(151);
		list.add(4);
		list.add(12);
		list.add(21);
		System.out.print("排序之前：");
		System.out.println(list);
//		Collections类里面提供了很多对集合操作的工具方法，直接通过类名字就可以调用
		Collections.sort(list);
		System.out.print("排序之前：");
		System.out.println(list);
//		倒序
		Collections.reverse(list);
		System.out.println(list);
//		打乱顺序
		Collections.shuffle(list);
		System.out.println(list);
//		获取最大值
		Integer max = Collections.max(list);
		System.out.println(max);
//		将整个集合填充成同一个值，第一个参数是要填充的集合，第二个参数是要填充的值
		Collections.fill(list, 8);
		System.out.println(list);
		
		
		
	}

}
