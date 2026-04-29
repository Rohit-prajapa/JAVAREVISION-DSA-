
import java.util.Scanner;

public class Prectics11 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int a;
        System.out.println("enter the 1st number");
        a=sc.nextInt();

        int b;
        System.out.println("enter the 2nd number ");
        b=sc.nextInt();

        int c;
        System.out.println("enter the 3rd number");
        c=sc.nextInt();
        System.out.println(Math.max(a,Math.max(b,c)));
    }
}
