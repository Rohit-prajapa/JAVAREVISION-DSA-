
import java.util.Scanner;

public class sumofevendigit {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number");
        n=sc.nextInt();

        int sum=0;
        while(n>0){
            int ld=n%10;
            n=n/10;
            if(ld%2!=0) continue;
            sum=sum+ld;
        }
        System.out.println(sum);
    }
}
