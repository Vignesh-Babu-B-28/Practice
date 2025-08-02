
import java.util.Scanner;
public class Switchcase{
    public static void main(String[]args){
        Scanner sc =new Scanner(System.in);
        char ch=sc.next().charAt(0);
        switch(ch){
            case 'R':
                System.out.println("RED");
                break;
            case 'B':
                System.out.println("BLUE");
                break;
            case 'G':
                System.out.println("GREEN");
                break;
            case 'O':
                System.out.println("ORANGE");
                break;
            case 'Y':
                System.out.println("YELLOW");
                break;
            case 'W':
                System.out.println("WHITE");
                break;
            default :
                System.out.println("INVALID");
                break;
        }
    }
    
}