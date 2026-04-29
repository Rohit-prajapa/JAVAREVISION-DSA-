
import java.util.Scanner;

public class prectics4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int x;
        System.out.println("enter the value of x");
        x=sc.nextInt();

        int y;
        System.out.println("enter the value of y");
        y=sc.nextInt();

        if(x>0 && y==0){
            System.out.println("it is lies on x axis");
        }
        else if(y>0 && x==0){
            System.out.println("it is lies on the y axis");
        }
        else if(x==0 && y==0){
            System.out.println("it is lies on origin");
        }
        else{
            System.out.println("invalid input");
        }
    }
}
