package com.niit.byte_stream;

/*需求;
        把E:\NIITmajor\Java\JavaPracticeAuxiliary\picture.jpg复制到模块目录下的picture.jpg思路:
        1:根据数据源创建字节输入流对象
        2:根据目的地创建字节输出流对象
        3:读写数据，复制图片(一次读取一个字节数组，一次写入一个字节数组)
        4:释放资源*/

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class CopyPicture {
    public static void main(String[] args) throws IOException {
//        根据数据源创建字节输入流对象
        FileInputStream fis = new FileInputStream("E:\\NIITmajor\\Java\\JavaPracticeAuxiliary\\picture.jpg");
//        根据目的地创建字节输出流对象
        FileOutputStream fos = new FileOutputStream("picture.jpg");
//        读写数据，复制图片(一次读取一个字节数组，一次写入一个字节数组)
        byte[] bytes = new byte[1024];
        int len;
        while ((len = fis.read()) != -1) {
            fos.write(bytes, 0, len);
        }
        fis.close();
        fos.close();
    }
}