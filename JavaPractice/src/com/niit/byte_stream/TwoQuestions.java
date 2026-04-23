package com.niit.byte_stream;
/*字节流写数据的两个小问题:
        1:字节流写数据如何实现换行呢?
        2:字节流写数据如何实现追加写入呢?*/

import java.io.FileOutputStream;
import java.io.IOException;

public class TwoQuestions {
    public static void main(String[] args) throws IOException {
//        创建字节流输出对象
//        FileOutputStream fos = new FileOutputStream("fos.txt");
//        字节流写数据如何实现追加写入
        FileOutputStream fos = new FileOutputStream("fos.txt",true);
        for (int i = 0; i < 10; i++) {
            fos.write("hella".getBytes());
            fos.write("\r\n".getBytes());
        }
        fos.close();
    }
}
