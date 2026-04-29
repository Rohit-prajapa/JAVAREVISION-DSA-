
import java.util.Scanner;

public class SortAnEvenOddArrays {
    static void swap(int[] arr, int i, int j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }
    static void EvenOdd(int[] arr){
        int n=arr.length;
        int i=0; 
        int j=n-1;
        while(i<j){
            if(arr[i]%2!=0 && arr[j]%2==0){
                swap(arr,i,j);
                i++;
                j--;
            }
            if(arr[i]%2==0) i++;
            if(arr[j]%2!=0) j--;
        }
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

        System.out.print("Original Arrays: ");
        printArrays(arr);

        EvenOdd(arr);
        System.out.print("Arrays after Sorting : ");
        printArrays(arr);
    }
}
