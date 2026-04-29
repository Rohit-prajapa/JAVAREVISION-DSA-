import java.util.Scanner;

public class RotateArray {
    static void  printArray(int[] arr){
        int n=arr.length;
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    static int[] rotateArray(int[] arr, int k){
        int n=arr.length;
        k=k%n;
        int[] ans=new int[n];
        int j=0;
        for(int i=n-k; i<n; i++){
            ans[j]=arr[i];
            j++;
        }

        for(int i=0; i<n-k; i++){
            ans[j]=arr[i];
            j++;
        }
        return ans;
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

        int k;
        System.out.println("enter the value of k");
        k=sc.nextInt();
        
        int[] c= rotateArray(arr,k);

        printArray(c);
    }
}
