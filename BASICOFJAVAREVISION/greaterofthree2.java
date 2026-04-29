
import java.util.Scanner;

public class greaterofthree2 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int a;
        System.out.println("enter the 1st number");
        a=sc.nextInt();

        int b;
        System.out.println("enter the 2nd number");
        b=sc.nextInt();

        int c;
        System.out.println("enter the 3rd number");
        c=sc.nextInt();


        if(a>b){
            if(a>c){
                System.out.println(a+"is greater");
            }
            else{
                System.out.println(c+" is greatre");
            }
        }
        else{
            if(b>c){
                System.out.println(b+" is greater");
            }
            else{
                System.out.println(c+" is greater");
            }
        }
    }
    
}
