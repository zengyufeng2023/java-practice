package com.niit.byte_stream;
/*需求:把文件fos.txt中的内容读取出来在控制台输出
        使用字节输入流读数据的步骤:
        1.创建字节输入流对象
        2.调用字节输入流对象的读数据方法
        3.释放资源*/

import java.io.FileInputStream;
import java.io.IOException;

public class ReadArraysData {
    public static void main(String[] args) throws IOException {
//        创建字节输入流对象
        FileInputStream fis = new FileInputStream("java.txt");
        byte[] bytes = new byte[1024];//1024及其整数倍
        int len;
//        调用字节输入流对象的读数据方法
        while ((len=fis.read())!=-1){
            System.out.println(new String(bytes,0,len));
        }
        fis.close();
    }

}
