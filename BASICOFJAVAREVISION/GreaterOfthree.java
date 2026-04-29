
import java.util.Scanner;

public class GreaterOfthree {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a;
        System.out.println("enter the 1st number: ");
        a=sc.nextInt();

        int b;
        System.out.println("enter the 2nd number ");
        b=sc.nextInt();

        int c;
        System.out.println("enter the 3rd number");
        c=sc.nextInt();

        if(a>b && a>c){
            System.out.println(a+" is greater number");
        }
        else if(b>a && b>c){
            System.out.println(b+" is greater number");
        }
        else{
            System.out.println(c+" is greater number");
        }
    }
}
