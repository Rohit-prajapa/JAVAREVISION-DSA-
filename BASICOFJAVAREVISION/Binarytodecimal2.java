
import java.util.Scanner;

public class Binarytodecimal2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int n;
        System.out.println("enter the binary number system");
        n=sc.nextInt();

        int sum=0;
        int pow=1;
        while(n>0){
            int ld=n%10;
            sum=sum+pow*ld;
            n=n/10;
            pow*=2;
        }
        System.out.println("decimal number is "+sum);
    }
}
