package college;

public class Book {
    public int sno;
    public String bookName;
    public String authorName;
    public int bookQty;
    public int bookQtyCopy;

    public Book(int sno, String bookName, String authorName, int qty) {
        this.sno = sno;
        this.bookName = bookName;
        this.authorName = authorName;
        this.bookQty = qty;
        this.bookQtyCopy = qty;
    }
}
