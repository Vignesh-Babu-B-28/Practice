import java.util.Scanner;
public class Palindrome{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        int n=num;
        int rev=0;
        while(num>0){
            int rem=num%10;
            rev=rev*10+rem;
            num/=10;
        }
        if(rev==n){
        System.out.println("Palindrome");
        }
        else{
            System.out.println("Not palindrome");
        }
    }
}