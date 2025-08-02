import java.util.Scanner;
public class Percent{
    public static void main(String[]args){
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter Gender: ");
    String gender=sc.nextLine();
    System.out.println("Enter Age: ");
    int age=sc.nextInt();
    if(gender.equals("Female")){
        if(age>=1 && age<=58){
            System.out.println("8.2%");
        }
        else if(age>=59 && age<=100){
            System.out.println("9.2%");
        }
    }
    else if (gender.equals("Male")){
        
            if(age>=1 && age<=58){
            System.out.println("8.4");
            }
            else if(age>=59 && age<=100){
                System.out.println("10.5");
            }
        
    }

    }
}