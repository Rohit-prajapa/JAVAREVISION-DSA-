
import java.util.Scanner;

public class CountNoOfelementGreaterThanx {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number of element");
        n=sc.nextInt();

        int[] arr=new int[n];
        System.out.println("enter the Arrays element");

        for(int i=0; i<arr.length; i++){
            arr[i]=sc.nextInt();
        }

        int x;
        System.out.println("enter the target element");
        x=sc.nextInt();

        int count=0;
        for(int i=0; i<arr.length; i++){
            if(arr[i]>x) count++;
        }
        System.out.print(count+" ");
    }
}
