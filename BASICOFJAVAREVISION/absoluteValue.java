
import java.util.Scanner;

public class absoluteValue {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number");
        n=sc.nextInt();

        if(n>0){
            System.out.println("the absolute value is "+n);
        }
        else{
            n=n*(-1);
            System.out.println("the absolute value is "+n);
        }
    }
}
