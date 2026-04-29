
import java.util.Scanner;

public class RotateArrays3 {
    static void printArrays(int[] arr){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    static void RotateInPlace(int[] arr,int k){
        int n=arr.length;
        k=k%n;
        reverseArrays(arr,0,n-k-1);
        reverseArrays(arr, n-k,n-1);
        reverseArrays(arr, 0, n-1);
    }
    static void  reverseArrays(int[] arr,int i, int j){
        int n=arr.length;
        
        while(i<j){
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
            j--;
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int n;
        System.out.println("enter the number of element");
        n=sc.nextInt();

        int[] arr=new int[n];
        System.out.println("enter "+n+" element");

        for(int i=0; i<arr.length; i++){
            arr[i]=sc.nextInt();
        }

        int k;
        System.out.println("enter the value of k");
        k=sc.nextInt();

        // reverseArrays(arr,k);
        RotateInPlace(arr, k);

        printArrays(arr);
    }
}
