class Person{
    String name;
    String dateOfBirth;
    Person(String name, String dateOfBirth){
        this.name=name;
        this.dateOfBirth=dateOfBirth;
    }
    void display(){
        System.out.println("Name: "+name);
        System.out.println("DOB: "+dateOfBirth);
    }
}
class Teacher extends Person{
    double Salary;
    String Subject;
    Teacher(String name, String dateOfBirth,double Salary , String Subject){
        super(name,dateOfBirth);
        this.Salary=Salary;
        this.Subject=Subject;   
    }
    void displayTeacher(){
        display();
        System.out.println("Salary: "+Salary);
        System.out.println("Subject"+Subject);
    }
}
class Student extends Person{
    String StudentId;
    Student(String name,String dateOfBirth,String StudentId){
        super(name,dateOfBirth);
        this.StudentId=StudentId;
    }
    void displayStudent(){
        display();
        System.out.println("StudentID: "+StudentId);
    }
}
class CollegeStudent extends Student{
    String CollegeName;
    String Year;
    CollegeStudent(String name,String dateOfBirth, String StudentID,String CollegeName,String Year){
        super(name,dateOfBirth,StudentID);
        this.CollegeName=CollegeName;
        this.Year=Year;
    }
    void displayCollegeStudent(){
        displayStudent();
        System.out.println("CollegeName: "+ CollegeName);
        System.out.println("Year: "+Year);
    }
}
public class CollegeApp{
    public static void main(String []args){
        Teacher t=new Teacher("KADAVUL","10-02-0000",4997.45,"ANBU");
        t.displayTeacher();
        System.out.println();
        Student s=new Student("MANI","10-07-2005","gavd44");
        s.displayStudent();
        System.out.println();
        CollegeStudent c=new CollegeStudent("NAATHAN","28-11-2004","vicy002","kncet CLG","FINAL");
        c.displayCollegeStudent();
    }
} 