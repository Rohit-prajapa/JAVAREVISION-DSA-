
import java.util.Scanner;

public class Gp {
    public static void main(String[] args) {
        Scanner sc=new  Scanner(System.in);
        int n;
        System.out.print("enter the number");
        n=sc.nextInt();

        int a;
        System.out.println("enter the 1st term of Gp");
        a=sc.nextInt();

        int r;
        System.out.println("enter the common ration ");
        r=sc.nextInt();

        for(int i=1; i<=n; i++){
            System.out.print(a+" ");
            a=a*r;
        }
    }
    
}
