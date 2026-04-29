
import java.util.Scanner;

public class DecimalToBinary {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number ");
        n=sc.nextInt();

        int ans=0;
        int pow=1;
        while(n>0){
            int parity=n%2;
            ans=ans+parity*pow;
            pow*=10;
            n=n/2;
        }
        System.out.println(ans);
    }
}
