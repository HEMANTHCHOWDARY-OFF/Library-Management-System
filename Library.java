package college;

import java.util.Scanner;

public class Library {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Books books = new Books();
        Students students = new Students();

        int choice;
        do {
            System.out.println("\n1.Add Book\n2.Show Books\n3.Register Student\n4.Show Students\n5.Issue Book\n6.Return Book\n0.Exit");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("SNo: ");
                    int sno = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Book Name: ");
                    String bn = sc.nextLine();
                    System.out.print("Author: ");
                    String an = sc.nextLine();
                    System.out.print("Quantity: ");
                    int q = sc.nextInt();
                    books.addBook(new Book(sno, bn, an, q));
                    break;

                case 2:
                    books.showAllBooks();
                    break;

                case 3:
                    sc.nextLine();
                    System.out.print("Student Name: ");
                    String sn = sc.nextLine();
                    System.out.print("Reg No: ");
                    String rn = sc.nextLine();
                    students.addStudent(new Student(sn, rn));
                    break;

                case 4:
                    students.showAllStudents();
                    break;

                case 5:
                    students.checkOutBook(books);
                    break;

                case 6:
                    students.checkInBook(books);
                    break;
            }
        } while (choice != 0);
    }
}
