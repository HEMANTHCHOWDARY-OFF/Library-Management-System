package college;
public class Student
{
    public String studentName;
    public String regNum;
    public Book[] borrowedBooks = new Book[3];
    public int booksCount = 0;

    public Student(String name, String regNum)
    {
        this.studentName = name;
        this.regNum = regNum;
    }
}
