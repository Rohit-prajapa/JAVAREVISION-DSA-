
import java.util.Scanner;

public class highestFactor {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number");
        n=sc.nextInt();

        int hf= 1;
        for(int i=1; i<=n/2; i++){
            if(n%i==0) 
                hf=i;
        }
        System.out.println("the hightest factor is "+hf);
    }

}
