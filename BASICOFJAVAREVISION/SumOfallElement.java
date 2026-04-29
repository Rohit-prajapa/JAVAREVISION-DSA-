
import java.util.Scanner;

public class SumOfallElement {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number of element");
        n=sc.nextInt();

        int[] arr=new int[n];
        System.out.println("enter the arrays element");

        for(int i=0; i<arr.length; i++){
            arr[i]=sc.nextInt();
        }

        int sum=0;
        for(int i=0; i<arr.length; i++){
            sum=sum+arr[i];
        }
        System.out.println("the sum of all the element in the given array is "+sum);
    }
    
}
