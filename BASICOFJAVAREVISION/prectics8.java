
import java.util.Scanner;

public class prectics8 {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int n;
    System.out.println("enter the number");
    n=sc.nextInt();

    int sum=0;
    int rev=0;
    while(n!=0){
        int ld=n%10;
        sum=sum+ld;
        rev=rev*10+ld;
         n=n/10;
    }
    System.out.println("the sum of the given number is "+sum);
    System.out.println("the rev of the given number is "+rev);
    }
}
