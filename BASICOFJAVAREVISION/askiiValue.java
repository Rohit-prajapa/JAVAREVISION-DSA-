
import java.util.Scanner;

public class askiiValue {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        char ch;
        System.out.println("enter the character: ");
        ch=sc.next().charAt(0);

        int a=(int) ch;
        System.out.println(a);
    }
}
