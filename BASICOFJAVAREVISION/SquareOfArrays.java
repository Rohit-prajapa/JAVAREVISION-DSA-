
import java.util.Scanner;

public class SquareOfArrays {
    static void SquareofArrays(int[] arr){
        int n=arr.length;
        for(int i=0; i<n; i++){
            System.out.print(arr[i]*arr[i]+" " );
        }
        System.out.println();
    }
    static void printArrays(int[] arr){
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

        printArrays(arr);
        SquareofArrays(arr);
    }
}
