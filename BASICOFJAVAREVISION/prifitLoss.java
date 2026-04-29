
import java.util.Scanner;

public class prifitLoss {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int sp;
        System.out.println("enter the selling price: ");
        sp=sc.nextInt();

        int cp;
        System.out.println("enter the cost price: ");
        cp=sc.nextInt();

        if(sp>cp){
            System.out.println("profit  "+(sp-cp));
        }
        else if(sp<cp){
            System.out.println("loss "+(cp-sp));
        }
        else{
            System.out.println("no profit and no loss");
        }
    }
}
