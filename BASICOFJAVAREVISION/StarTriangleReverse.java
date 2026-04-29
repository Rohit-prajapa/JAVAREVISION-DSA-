
import java.util.Scanner;

public class StarTriangleReverse {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.print("enter the number of row: ");
        n=sc.nextInt();

        int m;
        System.out.print("enter the number of column");
        m=sc.nextInt();

        for(int i=1; i<=n; i++){
            for(int j=1; j<=m; j++){
               if((i+j)<=n) System.out.print("  ");
               else System.out.print("* ");
            }
            System.out.println();
        }
    }
}
