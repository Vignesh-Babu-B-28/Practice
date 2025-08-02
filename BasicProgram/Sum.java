import java.util.Scanner;
public class Sum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int sum = 0;
        for (int num = sc.nextInt(); num > 0;sum += num % 10,num = num / 10) {    
        }
        System.out.println(sum);
        
    }
}