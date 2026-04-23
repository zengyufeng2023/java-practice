package com.niit.file;

import java.io.File;
import java.io.IOException;

public class Create {
    public static void main(String[] args) throws IOException {
        //需求1:我要在E:\NIITmajor\Java\java-practice\JavaPractice1目录下创建一个文件java.txt
        File f1 = new File("E:\\NIITmajor\\Java\\java-practice\\JavaPracticeAuxiliary\\java.txt");
        System.out.println(f1.createNewFile());

        //需求2:我要在E:\NIITmajor\Java\java-practice\JavaPractice1目录下创建一个目录JavaSE
        File f2 = new File("E:\\NIITmajor\\Java\\java-practice\\JavaPracticeAuxiliary\\javaee");
        System.out.println(f2.mkdir());

        //需求3:我要在E:\NIITmajor\Java\java-practice\JavaPractice1目录下创建一个多级目录JavawEB\\HTML
        File f3 = new File("E:\\NIITmajor\\Java\\java-practice\\JavaPracticeAuxiliary\\JavawEB\\HTML");
        System.out.println(f3.mkdirs());
        //需求4:我要在E:\NIITmajor\Java\java-practice\JavaPractice1目录下创建一个文件javase.txt
        File f4 = new File("E:\\NIITmajor\\Java\\java-practice\\JavaPracticeAuxiliary\\javase.txt");
        System.out.println(f4.mkdir());


    }
}
