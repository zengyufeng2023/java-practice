package com.niit.byte_stream;
/*需求:把“E:\NIITmajor\Java\JavaPracticeAuxiliary\Windows12.mp4”复制到模块目录下的“Windows12.mp4”
  思路:
        1:根据数据源创建字节输入流对象
        2:根据目的地创建字节输出流对象
        3:读写数据,复制图片(一次读取一个字节数组，一次写入一个字节数组)
        4:释放资源
        四种方式实现复制视频,并记录每种方式复制视频的时间
        1:基本字节流一次读写一个字节           共耗时：37063毫秒
        2:基本字节流一次读写一个字节数组       共耗时：65毫秒
        3:字节缓冲流一次读写一个字节           共耗时：138毫秒
        4:字节缓冲流一次读写一个字节数组        共耗时：17毫秒
*/


import java.io.*;

public class CopyVideo {
    public static void main(String[] args) throws IOException {
//        记录开始时间
        long startTime = System.currentTimeMillis();
//        method1();
        method2();
//        method3();
//        method4();
//        记录结束时间
        long endTime = System.currentTimeMillis();
        System.out.println("共耗时：" + (endTime - startTime) + "毫秒");

    }

    //    基本字节流一次读写一个字节
    public static void method1() throws IOException {
//        根据数据源创建字节输入流对象
        FileInputStream fis = new FileInputStream("E:\\NIITmajor\\Java\\JavaPracticeAuxiliary\\StartOfSpring.mp4");
//        根据目的地创建字节输出流对象
        FileOutputStream fos = new FileOutputStream("StartOfSpring.mp4");
        int by;
        while ((by = fis.read()) != -1) {
            fos.write(by);
        }
    }

    //    基本字节流一次读写一个字节数组
    public static void method2() throws IOException {
        FileInputStream fis = new FileInputStream("E:\\NIITmajor\\Java\\JavaPracticeAuxiliary\\StartOfSpring.mp4");
        FileOutputStream fos = new FileOutputStream("StartOfSpring.mp4");
        byte[] bytes = new byte[1024];
        int len;
        while ((len = fis.read(bytes)) != -1) {
            fos.write(bytes, 0, len);
        }
        fis.close();
        fos.close();
    }

    //    字节缓冲流一次读写一个字节
    public static void method3() throws IOException {
        BufferedInputStream bis = new BufferedInputStream(new FileInputStream("E:\\NIITmajor\\Java\\JavaPracticeAuxiliary\\StartOfSpring.mp4"));
        BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream("StartOfSpring.mp4"));
        int by;
        while ((by = bis.read()) != -1) {
            bos.write(by);
        }
        bis.close();
        bos.close();
    }

    //    字节缓冲流一次读写一个字节数组
    public static void method4() throws IOException {
        BufferedInputStream bis = new BufferedInputStream(new FileInputStream("E:\\NIITmajor\\Java\\JavaPracticeAuxiliary\\StartOfSpring.mp4"));
        BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream("StartOfSpring.mp4"));
        byte[] bytes = new byte[1024];
        int len;
        while ((len = bis.read(bytes)) != -1) {
            bos.write(bytes, 0, len);
        }
        bis.close();
        bos.close();
    }

}
