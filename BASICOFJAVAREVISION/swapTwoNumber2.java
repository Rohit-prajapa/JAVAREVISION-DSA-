
import java.util.Scanner;

public class swapTwoNumber2 {
    public static void swap(int [] a, int [] b) {
        int temp=a[0];
        a[0]=b[0];
        b[0]=temp; 
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);   
        int[] a={10};
        int[] b={20};
        System.out.println(a[0]+" "+b[0]);
        swap(a,b);
        System.out.println(a[0]+" "+b[0]);
    }
}
