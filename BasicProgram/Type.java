import java.util.Scanner;
class Type{
    public static void main(String[]args){
        Scanner sc= new Scanner(System.in);
        char ch=sc.next().charAt(0);
        if(ch>='0' && ch<='9'){
            System.out.println("Number ");
        }
        else if((ch>='a'&& ch<='z')|| (ch>='A'&& ch<='Z')){
            System.out.println("Alphabets");

        }
        else{
            System.out.println("Special Character");

        }
}
}