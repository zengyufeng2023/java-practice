package com.niit.inherit.library.book;

public class BookList {
    private Book[] books = new Book[10];
    //    存储书的数量
    private int usedSize;

    /**
     * 事先通过构造方法﹑初始化的时候给数组里面预3本书，usedSize = 3;
     */
    public BookList(){
        books[0]=new Book("三国演义","罗贯中",89,"小说");
        books[1]=new Book("西游记","吴承恩",80,"小说");
        books[2]=new Book("红楼梦","曹雪芹",70,"小说");
        this.usedSize=3;
    }
    public int getUsedSize(){
        return usedSize;
    }

    public void setUsedSize(int i){
        this.usedSize=usedSize;
    }

    public Book gePos(int pos){
        return books[pos];
    }

    /**
     * 存储一本书到指定位置，当前最后存储书的位置
     */
    public void setBooks(Book book,int pos){
        books[pos]=book;
    }

}
