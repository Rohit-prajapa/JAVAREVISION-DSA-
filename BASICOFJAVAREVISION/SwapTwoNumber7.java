
import java.util.Scanner;

public class SwapTwoNumber7 {
    static void swapWithtemp(int a, int b){
        System.out.println(a+" "+b);
        a=a+b;
        b=a-b;
        a=a-b;
        System.out.println(a+" "+b);
    }
    static void swap(int a, int b){
        System.out.println(a+" "+b);

        int temp=a;
        a=b;
        b=temp;
        System.out.println(a+" "+b);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a;
        System.out.println("enter the first number");
        a=sc.nextInt();

        int b;
        System.out.println("enter the 2nd number ");
        b=sc.nextInt();

        swap(a,b);

        System.out.println();
        swapWithtemp(a, b);
    }
}
