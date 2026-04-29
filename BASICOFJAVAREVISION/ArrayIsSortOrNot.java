import java.util.Scanner;

public class ArrayIsSortOrNot {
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

        boolean flag=true; //  sorted
        for(int i=1; i<arr.length; i++){
            if(arr[i]<arr[i-1]){
                flag=false;
                break;
            }
        }
        if(flag==true) System.out.println("Array is sorted");
        else System.out.println("Arrays is not Sorted");
    }
}
