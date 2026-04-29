
import java.util.Scanner;

public class PrimeNumber2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number");
        n=sc.nextInt();
        boolean flag=false; // false means prime
        for(int i=2; i<n; i++){
            if(n%i==0){
                flag=true;
                break;
            }
        }
        if(n==1) System.out.println("neither prime nor composite");
        else if(flag==false){
            System.out.println("it is a prime");
        }
        else{
            System.out.println("it is a composite number");
        }
    }
}
