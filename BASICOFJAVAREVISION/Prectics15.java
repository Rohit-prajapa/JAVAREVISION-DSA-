
import java.util.Scanner;

public class Prectics15 {
 public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      int age;
      System.out.println("enter the age of student: ");
      age=sc.nextInt();

      if(age>=18){
        System.out.println("adult");
      }
      else if(age>12 && age<18){
        System.out.println("teenager");
      }
      else{
        System.out.println("children");
      }
 }
}
