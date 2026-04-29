
import java.util.Scanner;

public class SumOfLtoR {
    static void printArrays(int[] arr){
        int n=arr.length;
        
        for(int i=1; i<n; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
         int n;
        System.out.println("enter the number of element");
        n=sc.nextInt();

        int[] arr=new int[n+1];
        System.out.println("enter "+n+" element");

        for(int i=1; i<=n; i++){
            arr[i]=sc.nextInt();
        }

        printArrays(arr);
    }
}
