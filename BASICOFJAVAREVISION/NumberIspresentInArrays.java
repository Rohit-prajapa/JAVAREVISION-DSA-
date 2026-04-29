
import java.util.Scanner;

public class NumberIspresentInArrays {
    static void searchInArrays(int[] arr, int x){
        boolean flag=false;
        for(int i=0; i<arr.length; i++){
            if(arr[i]==x){
                flag=true;
                break;
            }
        }
        if(flag==true) System.out.println("element is found");
        else System.out.println("element is not found ");
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int n;
        System.out.println("enter the number of element");
        n=sc.nextInt();

        int[] arr=new int[n];
        System.out.println("enter "+n+" element");

        for(int i=0; i<arr.length; i++){
            arr[i]=sc.nextInt();
        }

        int x;
        System.out.println("enter the element that search");
        x=sc.nextInt();
        searchInArrays(arr,x);
    }
}
