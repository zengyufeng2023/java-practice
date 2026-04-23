package com.niit.byte_stream;
/*需求:
        把“E:\NIITmajor\Java\JavaPracticeAuxiliary\java.txt”复制到模块目录下的“java.txt”
        数据源:
        E:\NIITmajor\Java\JavaPracticeAuxiliary\java.txt ---读数据--- InputStream --- FileInputStream目的地:
        java.txt ---写数据--- OutputStream --- FileOutputStream
   思路:
        1:根据数据源创建字节输入流对象
        2:根据目的地创建字节输出流对象
        3:读写数据，复制文本文件(一次读取一个字节，一次写入一个字节)
        4:释放资源*/

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class CopyText {
    public static void main(String[] args) throws IOException {
//        根据数据源创建字节输入流对象
        FileInputStream fis = new FileInputStream("E:\\NIITmajor\\Java\\JavaPracticeAuxiliary\\java.txt");
//        根据目的地创建字节输出流对象
        FileOutputStream fos = new FileOutputStream("java.txt");
//        读写数据，复制文本文件(一次读取一个字节，一次写入一个字节)
        int by;
        while ((by = fis.read()) != -1) {
            fos.write(by);
        }
        fis.close();
        fos.close();
    }
}
