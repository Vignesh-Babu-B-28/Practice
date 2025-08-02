import java.util.Scanner;
class Avg{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
            int n=sc.nextInt();
            int sum=0;
            int [] arr=new int[n];
            for (int i=0;i<n;i++){
                arr[i]=sc.nextInt();
            }
            // int arr2[]=new int[n];
            // for(int i=0;i<n;i++){
            //    arr2[i]==arr[i];
            //  }
            // for(int i=0;i<n;i++){
            //     System.out.print(arr2[i]+" ");
            // }
            // System.out.println();
            for(int i=0;i<n;i++){
              sum+=arr[i];
            }
            System.out.println(sum);
            System.out.println((double)sum/n);
    }
}