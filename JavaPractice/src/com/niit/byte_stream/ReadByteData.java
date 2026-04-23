package com.niit.byte_stream;
/*需求:
        把文件fos.txt中的内容读取出来在控制台输出
        FileInputStream:从文件系统中的文件获取输入字节
        FileInputStream(String name):通过打开与实际文件的连接来创建一个FiLeInputStream ,该文件由文件系统中的路径名
        使用字节输入流读数据的步骤:
        1:创建字节输入流对象
        2:周用字节输入流对象的读数据方法3:释放资源*/

import java.io.FileInputStream;
import java.io.IOException;

public class ReadByteData {
    public static void main(String[] args) throws IOException {
//        创建字节流对象
//        FileInputStream(String name)
        FileInputStream fis = new FileInputStream("fos.txt");

        int by;
        /*fis.read():读数据
          by=fis.read():把读取到的数据赋值给by
           by != -1:判断读取到的数据是否是-1*/
        while ((by = fis.read()) != -1) {
            System.out.print((char) by);
        }
        fis.close();

    }
}
