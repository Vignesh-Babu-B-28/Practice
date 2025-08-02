class Divisible{
    public static void main(String[]args){
        int count=0;
        int num=1;
        while(true){
            num++;
            if(num%6==0  && num%5==0){
                System.out.println(num);
                count++;
            
        }if(count==5){
            break;
        }
        }
    }
}