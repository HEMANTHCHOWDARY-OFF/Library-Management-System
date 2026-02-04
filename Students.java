package college;

import java.util.Scanner;

public class Students {
    Scanner sc = new Scanner(System.in);
    Student[] students = new Student[50];
    public static int count = 0;

    public void addStudent(Student s) {
        students[count++] = s;
        System.out.println("Student registered successfully.");
    }

    public void showAllStudents() {
        System.out.println("Name\tReg No");
        for (int i = 0; i < count; i++) {
            System.out.println(students[i].studentName + "\t" + students[i].regNum);
        }
    }

    public int isStudent() {
        System.out.print("Enter Reg Number: ");
        String reg = sc.next();
        for (int i = 0; i < count; i++) {
            if (students[i].regNum.equalsIgnoreCase(reg)) {
                return i;
            }
        }
        System.out.println("Student not found.");
        return -1;
    }

    public void checkOutBook(Books book) {
        int index = isStudent();
        if (index == -1) return;

        if (students[index].booksCount >= 3) {
            System.out.println("Cannot borrow more than 3 books.");
            return;
        }

        Book b = book.checkOutBook();
        if (b != null) {
            students[index].borrowedBooks[students[index].booksCount++] = b;
            System.out.println("Book issued successfully.");
        }
    }

    public void checkInBook(Books book) {
        int index = isStudent();
        if (index == -1) return;

        Student s = students[index];
        System.out.print("Enter Book Serial Number: ");
        int sno = sc.nextInt();

        for (int i = 0; i < s.booksCount; i++) {
            if (s.borrowedBooks[i].sno == sno) {
                book.checkInBook(s.borrowedBooks[i]);
                s.borrowedBooks[i] = null;
                s.booksCount--;
                System.out.println("Book returned successfully.");
                return;
            }
        }
        System.out.println("Book not found with student.");
    }
}
