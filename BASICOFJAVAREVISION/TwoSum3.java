
import java.util.Scanner;

public class TwoSum3 {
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

        int target;
        System.out.println("enter the target value: ");
        target=sc.nextInt();

        int total=0;
        for(int i=0; i<arr.length; i++){
            for(int j=i+1; j<arr.length; j++){
                if(arr[i]+arr[j]==target) {
                   total++;
                }
            }
        }
         System.out.println("total number of pair is "+total);
    }
}
