
import java.util.Scanner;

public class prectics {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        double radius;
        System.out.println("enter the radius of the circle: ");
        radius=sc.nextDouble();

        double area=3.14*radius*radius;
        System.out.println("the area of the circle is "+area);
    }
}
