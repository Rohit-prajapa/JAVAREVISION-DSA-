
import java.util.Scanner;

public class StarTriangleUlta {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number of row: ");
        n=sc.nextInt();

        int m;
        System.out.println("enter the number of column");
        m=sc.nextInt();

        for(int i=1; i<=n; i++){
            for(int j=1; j<=(n+1-i); j++){
                if(i%2!=0)  System.out.print((char)(i+64)+" ");
                else System.out.print(i+" ");
            }
            System.out.println();
        }
    }
}
