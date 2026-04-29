
import java.util.Scanner;

public class SortArrays {
    static void SortzeroAndOne(int[] arr){
        int n=arr.length;

        int zero=0;
        for(int i=0; i<n; i++){
            if(arr[i]==0) zero++;
        }

        for(int i=0; i<n; i++){
            if(i<zero) arr[i]=0;
            else arr[i]=1;
        }
    }
    static void printArray(int[] arr){
        int n=arr.length;
        for(int i=0; i<n; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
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

        System.out.print("Original Arrays is ");
        printArray(arr);

        SortzeroAndOne(arr);
        System.out.print("Arrays after sorting: ");

         printArray(arr);
    }
}
