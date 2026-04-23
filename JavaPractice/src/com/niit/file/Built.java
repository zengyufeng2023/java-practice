package com.niit.file;
/*File类删除功能:
public boolean delete():删除由此抽象路径名表示的文件或目录*/

import java.io.File;
import java.io.IOException;

public class Built {
    public static void main(String[] args) throws IOException {
//        需求1:在当前模块目录下创建java.txt文件
        File f1 = new File("java.txt");
        System.out.println(f1.createNewFile());

//        需求2:删除当前模块目录下的java.txt文件
        System.out.println(f1.delete());
        System.out.println("-------------------");

//        需求3:在当前模块目录下创建javaitem目录
        File f2 = new File("javaitem");
        System.out.println(f2.mkdir());

//        需求4:册删除当前模块目录下的javaitem目录
        System.out.println(f2.delete());
        System.out.println("-------------------");

//        需求5:在当前模块下创建一个目录javaitem,然后在该目录下创建一个文件java.txt
        File f3 = new File("javaitem");
        System.out.println(f3.mkdir());
        File f4 = new File("javaitem\\java.txt");
        System.out.println(f4.createNewFile());

//        需求6:删除当前模块下的目录javaitem
        System.out.println(f4.delete());
        System.out.println(f3.delete());

    }
}
