package springdemo;

public class College {
    private Student student;

    // Constructor-based injection
    public College(Student student) {
        this.student = student;
    }

    public void showInfo() {
        System.out.println("Welcome to ABC College!");
        student.display();
    }
}
