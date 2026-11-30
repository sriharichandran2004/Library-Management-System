import java.util.ArrayList;
import java.util.List;

public class Student {
    private int studentId;
    private String name;
    private String department;
    private String email;
    private List<Integer> issuedBookIds;

    public Student() {
        this.issuedBookIds = new ArrayList<>();
    }

    public Student(int studentId, String name, String department, String email) {
        this.studentId = studentId;
        this.name = name;
        this.department = department;
        this.email = email;
        this.issuedBookIds = new ArrayList<>();
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<Integer> getIssuedBookIds() {
        return issuedBookIds;
    }

    public void issueBook(int bookId) {
        this.issuedBookIds.add(bookId);
    }

    public void returnBook(int bookId) {
        this.issuedBookIds.remove(Integer.valueOf(bookId));
    }

    public void displayStudent() {
        System.out.println("------------------------------------------------------------");
        System.out.println("Student ID     : " + studentId);
        System.out.println("Name           : " + name);
        System.out.println("Department     : " + department);
        System.out.println("Email          : " + email);
        System.out.println("Issued Books   : " + issuedBookIds);
        System.out.println("------------------------------------------------------------");
    }
}