
import java.util.Scanner;

public class findElement {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number of element");
        n=sc.nextInt();

        int[] arr=new int[n];
        System.out.println("enter the element of array: ");


        for(int i=0; i<arr.length; i++){
            arr[i]=sc.nextInt();
        }

        int x;
        System.out.println("enter the element that search");
        x=sc.nextInt();

        boolean flag=false;// elemnt not found
        for(int i=0; i<arr.length; i++){
            if(arr[i]==x){
               flag=true;
                break;
            }
        }
        if(flag==true){  // flag true means element found
            System.out.println("element found");
        }
        else{
            System.out.println("element is not found");
        }
        
    }
}
