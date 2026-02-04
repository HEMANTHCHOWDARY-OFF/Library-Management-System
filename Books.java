package college;

import java.util.Scanner;

public class Books {
    Scanner sc = new Scanner(System.in);
    Book[] books = new Book[50];
    public static int count = 0;

    public void addBook(Book b) {
        if (count >= 50) {
            System.out.println("Library is full.");
            return;
        }
        books[count++] = b;
        System.out.println("Book added successfully.");
    }

    public void showAllBooks() {
        System.out.println("SNo\tBook\tAuthor\tAvailable\tTotal");
        for (int i = 0; i < count; i++) {
            Book b = books[i];
            System.out.println(b.sno + "\t" + b.bookName + "\t" + b.authorName +
                    "\t" + b.bookQtyCopy + "\t\t" + b.bookQty);
        }
    }

    public int isAvailable(int sno) {
        for (int i = 0; i < count; i++) {
            if (books[i].sno == sno && books[i].bookQtyCopy > 0) {
                return i;
            }
        }
        return -1;
    }

    public Book checkOutBook() {
        System.out.print("Enter Book Serial Number: ");
        int sno = sc.nextInt();
        int index = isAvailable(sno);
        if (index != -1) {
            books[index].bookQtyCopy--;
            return books[index];
        }
        System.out.println("Book not available.");
        return null;
    }

    public void checkInBook(Book b) {
        for (int i = 0; i < count; i++) {
            if (books[i].sno == b.sno) {
                books[i].bookQtyCopy++;
                return;
            }
        }
    }
}
