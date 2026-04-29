
import java.util.Scanner;

public class productOfgivenDigit {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.print("enter the number");
        n=sc.nextInt();

        int prod=1;
        while(n>0){
            int ld=n%10;
             n=n/10;
             if(ld==0) continue;
             prod=prod*ld;
           
        }
        System.out.println("the product of the given number is "+prod);
    }
}
