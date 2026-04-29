
import java.util.Scanner;

public class prectics6 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.print("enter the number");
        n=sc.nextInt();

        for(int i=1; i<=n; i++){
            if(i%2==0) System.out.println(i+" ");
        }
    }
}
