package com.niit.byte_stream;
/*FileOutputStream:文件输出流用于将数据写入File
        FileoutputStream (String name):创建文件输出流以指定的名称写入文件*/

import java.io.FileOutputStream;
import java.io.IOException;

public class WriteData {
    public static void main(String[] args) throws IOException {
//        创建字节输出流对象
//        FileOutputstream (String name):创建文件输出流以指定的名称写入文件
        FileOutputStream fos = new FileOutputStream("fos.txt");
        /*做了三件事情:
        A:调用系统功能创建了文件
        B:创建了字节输出流对象
        C:让字节输出流对象指向创建好的文件*/
//        void write (int b):将指定的字节写入此文件输出流
        fos.write(97);
//        释放资源
        fos.close();


    }


}
