
import java.util.Scanner;

public class GreaterThanx {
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
        System.out.println("enter the value of x:");
        x=sc.nextInt();

        int count=0;
        for(int i=0; i<arr.length; i++){
            if(arr[i]>x) count++;
        }
        System.out.println("the number of element strickly greater than "+x+" is "+count);
    }
}
