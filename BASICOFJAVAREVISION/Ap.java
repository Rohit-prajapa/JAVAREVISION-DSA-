
import java.util.Scanner;

public class Ap {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number");
        n=sc.nextInt();
        // for(int i=1; i<=(2*n-1); i=i+2){
        //     System.out.print(i+" ");
        // }
        int a=1;
        for(int i=1; i<=n; i++){
            System.out.print(a+" ");
             a=a+2;
        }
    }
}
