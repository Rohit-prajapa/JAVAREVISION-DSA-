
import java.util.Scanner;

public class SecondLargest {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enetr the number of element");
        n=sc.nextInt();

        int[] arr=new int[n];
        System.out.println("enter the arrays element: ");

        for(int i=0; i<arr.length; i++){
            arr[i]=sc.nextInt();
        }

        int mx=Integer.MIN_VALUE;
        for(int i=0; i<arr.length; i++){
            if(arr[i]>mx) mx=arr[i];
        }

        int smx=Integer.MIN_VALUE;
        for(int i=0; i<arr.length; i++){
            if(arr[i]>smx && arr[i]<mx) smx=arr[i];
        }
        System.out.println(smx+" ");
    }
}
