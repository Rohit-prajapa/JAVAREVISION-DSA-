
import java.util.Scanner;

public class CompositeNumbar {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number: ");
        n=sc.nextInt();

        for(int i=2; i<n; i++){
            if(n%i==0){
                System.out.println("it is composite number");
                break;
            }
            else System.out.println("it is not a composite number");
            break;
        }
    }
}
