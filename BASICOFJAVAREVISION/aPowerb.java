
import java.util.Scanner;

public class aPowerb {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a;
        System.out.println("enter the base value");
        a=sc.nextInt();

        int b;
        System.out.println("enter the power value ");
        b=sc.nextInt();

        int ans=1;
        for(int i=1; i<=b; i++){
            ans=ans*a;
        }
        System.out.println(a+" raised to power "+b+" is : "+ans);
    }
    
}
