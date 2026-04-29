
import java.util.Scanner;

public class Sumoftwo {
    public static int sum(int a, int b){
        return a+b;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a;
        System.out.println("enter the 1st number");
        a=sc.nextInt();

        int b;
        System.out.println("enter the 2nd number ");
        b=sc.nextInt();

        int c=sum(a,b);
        System.out.println("sum is "+c);
    }
}
