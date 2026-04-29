
import java.util.Scanner;

public class MaximumInArray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number of element: ");
        n=sc.nextInt();

        int[] arr=new int[n];
        System.out.println("enter the element of Arrays");

        for(int i=0; i<arr.length; i++){
            arr[i]=sc.nextInt();
        }

        int mx=Integer.MIN_VALUE;

        for(int i=0; i<arr.length; i++){
            if(arr[i]>mx) mx=arr[i];
        }
        System.out.println("the maximum element in this arrays is "+mx);
    }
}
