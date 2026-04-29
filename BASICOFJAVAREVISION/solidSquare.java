
import java.util.Scanner;

public class solidSquare {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number row & col: ");
        n=sc.nextInt();

        int m;
        System.out.println("enter the number of column");
        m=sc.nextInt();

        for(int i=1; i<=n; i++){
            for(int j=1; j<=m; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
