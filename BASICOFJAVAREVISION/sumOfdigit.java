
import java.util.Scanner;

public class sumOfdigit {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number");
        n=sc.nextInt();

        int sum=0;
        while(n>0){
            int ld=n%10;
            sum=sum+ld;
            n=n/10;
            
        }
        System.out.println("the sum of the given digit is "+sum);
    }
}
