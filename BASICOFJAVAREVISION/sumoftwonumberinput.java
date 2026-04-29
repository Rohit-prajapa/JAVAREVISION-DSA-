
import java.util.Scanner;

public class sumoftwonumberinput {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a;
        System.out.println("enter the 1st number ");
        a=sc.nextInt();

        int b;
        System.out.println("enter the 2nd number :");
        b=sc.nextInt();

        int c=a+b;
        System.out.println("the sum of the two number is "+c);
    }
}
