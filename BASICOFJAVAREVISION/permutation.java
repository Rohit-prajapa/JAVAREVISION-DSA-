
import java.util.Scanner;

public class permutation {
    public static int fact(int n){
        int fact=1;
        for(int i=1; i<=n; i++){
            fact=fact*i;
        }
        return fact;
    }
    public static int npr(int n, int r){
        return fact(n)/(fact(n-r));
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the value of n");
        n=sc.nextInt();

        int r;
        System.out.println("enter the value of r");
        r=sc.nextInt();

        int ans=npr(n,r);
        System.out.println(ans+" ");
    }
}
