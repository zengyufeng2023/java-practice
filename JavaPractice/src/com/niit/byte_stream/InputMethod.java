package com.niit.byte_stream;
/*
构造方法:
        FileoutputStream (String name):创建文件输出流以指定的名称写入文件
        FiLeOutputStream (File file):创建文件输出流以写入由指定的 File对象表示的文件写数据的三种方式:
        void write (int b):将指定的字节写入此文件输出流—次写一个字节数据
        void write (byte[ ] b):将 b.Length字节从指定的字节数组写入此文件输出流一次写一个字节数组数据
        void write (byte[] b， int off，int len):将len字节从指定的字节数组开始，从偏移量off开始写入此文件输出流—次写一个字节数组的部分数据
*/

import java.io.FileOutputStream;
import java.io.IOException;

public class InputMethod {
    public static void main(String[] args) throws IOException {
//        FileoutputStream (String name):创建文件输出流以指定的名称写入文件
        FileOutputStream fos = new FileOutputStream("fos.txt");
//        void write (int b):将指定的字节写入此文件输出流—次写一个字节数据
//        fos.write(97);
//        fos.write(98);
//        fos.write(99);
//        fos.write(100);
//        fos.write(101);

//        void write (byte[ ] b):将b.length字节从指定的字节数组写入此文件输出流
        byte[] bys = {98, 99, 100, 101, 102};
//        byte[] getBytes ():返回字符串对应的字节数组
//        byte[] bys1="abcde".getBytes();
        fos.write(bys, 0, bys.length);
//        void write (byte[] b， int off，int len):将len字节从指定的字节数组开始，从偏移量off开始写入此文件输出流—次写一个字节数组的部分数据
//        fos.write(bys1,1,3);
        fos.close();

    }
}
