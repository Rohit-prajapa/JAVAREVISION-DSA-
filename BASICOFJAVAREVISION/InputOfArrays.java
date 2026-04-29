
import java.util.Scanner;

public class InputOfArrays {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.print("enter the number of input");
        n=sc.nextInt();

        int[] arr=new int[n];
        System.out.print("enter the Arrays element: ");
        for(int i=0; i<arr.length; i++){
            arr[i]=sc.nextInt();
        }

        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
    }
}
