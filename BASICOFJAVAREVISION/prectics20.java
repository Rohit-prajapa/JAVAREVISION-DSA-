
import java.util.Scanner;

public class prectics20 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number of row: ");
        n=sc.nextInt();

        for(int i=1; i<=n; i++){
            for(int j=i; j<=n; j++){
                System.out.print(j+" ");
            }
            for(int j=i-1; j>=1; j--){
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }
}
