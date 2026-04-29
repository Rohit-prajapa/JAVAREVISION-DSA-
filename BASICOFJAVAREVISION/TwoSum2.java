
import java.util.Scanner;

public class TwoSum2 {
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

        int x;
        System.out.println("enter the value of x ");
        x=sc.nextInt();

        boolean flag=false; // element not found
        for(int i=0; i<arr.length; i++){
            for(int j=i+1; j<arr.length; j++){
                if(arr[i]+arr[j]==x) System.out.println("element is founr at Index "+i+" and Index "+j);
                flag=true;
                break;
            }
        }
    }
}
