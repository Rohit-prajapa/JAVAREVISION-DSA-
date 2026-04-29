
import java.util.Scanner;

public class reverseOftheNumber {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number");
        n=sc.nextInt();

        int rev=0;
        while(n!=0){
            int ld=n%10;
            rev=rev*10+ld;
             n=n/10;

        }
    System.out.println("the reverse of the given number is "+rev);
    }
}
