
import java.util.Scanner;

public class prectics3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a;
        System.out.println("enter the 1st number: ");
        a=sc.nextInt();

        int b;
        System.out.println("enter the 2nd number ");
        b=sc.nextInt();

        System.out.println("the remainder when "+a+" is divided by "+b+" is :"+(a%b));
    }
}
