
import java.util.Scanner;

public class SwapTwoNumber {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a;
        System.out.println("enter the 1st number");
        a=sc.nextInt();

        int b;
        System.out.println("enter the 2nd number");
        b=sc.nextInt();

        System.out.println(a+" "+b);
        
        int temp=a;
        a=b;
        b=temp;

        System.out.println(a+" "+b);
    }
}
