
import java.util.Scanner;

public class prectics17 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a;
        System.out.println("enter the base value");
        a=sc.nextInt();

        int b;
        System.out.println("enter the power value ");
        b=sc.nextInt();

        int pow=1;
        for(int i=1; i<=b; i++){
            pow=pow*a;
        }
        System.out.println(a+" raised to power "+b+" is "+pow);
    }
}
