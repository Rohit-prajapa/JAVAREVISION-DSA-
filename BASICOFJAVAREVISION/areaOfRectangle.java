
import java.util.Scanner;

public class areaOfRectangle {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int length;
        System.out.println("enter the length");
        length=sc.nextInt();

        int breadth;
        System.out.println("enter the breadth");
        breadth=sc.nextInt();

        int area=length*breadth;
        int perimeter=2*(length+breadth);

        if(area>perimeter){
            System.out.println("area is greater than perimeter ");
        }
        else{
            System.out.println("perimeter is greater than area");
        }
    }
}
