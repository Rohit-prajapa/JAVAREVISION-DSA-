
import java.util.Scanner;

public class countdigit {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number");
        n=sc.nextInt();
        
        int count=0;
        if(n==0) count++;
        while(n>0){
            n=n/10;
            count++;
        }
        System.out.println(count);
    }
}
