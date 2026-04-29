
import java.util.Scanner;

public class ReverseArrays3 {
    static void printArray(int[] arr){
         for(int i=0; i<arr.length; i++ ){
            System.out.print(arr[i]+" ");
        }
    }
    static int[] reverse(int[] arr){
        int n=arr.length;
        int[] ans=new int[n];
        int j=0;
        for(int i=n-1; i>=0; i--){
            ans[j]=arr[i];
            j++;
        }
        return ans;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int n;
        System.out.println("engter the number of element");
        n=sc.nextInt();

        int[] arr=new int[n];
        System.out.println("enter "+n+" element");


        for(int i=0; i<arr.length; i++){
            arr[i]=sc.nextInt();
        }

        int[] ans=reverse(arr);

        printArray(ans);
    }
}
