class Person {
    String name;
    String dateOfBirth;

    Person(String name, String dateOfBirth) {
        this.name = name;
        this.dateOfBirth = dateOfBirth;
    }

    void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Date of Birth: " + dateOfBirth);
    }
}
class Teacher extends Person {
    double salary;
    String subject;

    Teacher(String name, String dateOfBirth, double salary, String subject) {
        super(name, dateOfBirth);
        this.salary = salary;
        this.subject = subject;
    }

    void displayTeacherInfo() {
        displayInfo();
        System.out.println("Salary: " + salary);
        System.out.println("Subject: " + subject);
    }
}
class Student extends Person {
    String studentId;

    Student(String name, String dateOfBirth, String studentId) {
        super(name, dateOfBirth);
        this.studentId = studentId;
    }

    void displayStudentInfo() {
        displayInfo();
        System.out.println("Student ID: " + studentId);
    }
}
class CollegeStudent extends Student {
    String collegeName;
    String year;

    CollegeStudent(String name, String dateOfBirth, String studentId, String collegeName, String year) {
        super(name, dateOfBirth, studentId);
        this.collegeName = collegeName;
        this.year = year;
    }

    void displayCollegeStudentInfo() {
        displayStudentInfo();
        System.out.println("College Name: " + collegeName);
        System.out.println("Year of Study: " + year);
    }
}
public class SchoolApp {
    public static void main(String[] args) {
        Teacher teacher = new Teacher("Mr. Ramesh", "01-01-1980", 50000.00, "Mathematics");
        System.out.println("=== Teacher Details ===");
        teacher.displayTeacherInfo();
        System.out.println();


        Student student = new Student("Siva", "15-08-2006", "S123");
        System.out.println("=== Student Details ===");
        student.displayStudentInfo();
        System.out.println();


        CollegeStudent collegeStudent = new CollegeStudent("Vignesh", "20-03-2004", "C456", "ABC College of Tech", "Third");
        System.out.println("=== College Student Details ===");
        collegeStudent.displayCollegeStudentInfo();
    }
}
