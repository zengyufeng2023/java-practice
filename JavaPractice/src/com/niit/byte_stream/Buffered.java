package com.niit.byte_stream;
/*字节缓冲流:
        BufferOutputStream  BufferedInputStream
        构造方法:
        字节缓冲输出流:BufferedlDutputStream (OutputStream out)
        字节缓冲输入流:BufferedInputStream (InputStream in)*/

import java.io.BufferedOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Buffered {
    public static void main(String[] args) throws IOException {
//        字节缓冲输出流:BufferedlDutputStream (OutputStream out)
        BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream("java.txt"));
//        写数据
        bos.write("HELLO\r\n".getBytes());
        bos.write("world\r\n".getBytes());
//        释放资源
        bos.close();

    }
}
