import java.util.Scanner;

public class SortSquare {
    static void reverse(int[] ans){
        int n=ans.length;
        for(int i=n-1; i>=0; i--){
            System.out.print(ans[i]+" ");
        }
        System.out.println();
    }
    static int[] sortArrays(int[] arr){
        int n=arr.length;
        int i=0; 
        int j=n-1;

        int[] ans=new int[n];
        int k=0;
        while(i<=j){
            if(Math.abs(arr[i])> Math.abs(arr[j])){
                ans[k]=arr[i]*arr[i];
                k++;
                i++;
            }
            else{
                ans[k]=arr[j]*arr[j];
                k++;
                j--;
            }
        }
        return ans;
    }
    static void printArrays(int[] arr){
        int n=arr.length;
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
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
        printArrays(arr);

        int[] ans=sortArrays(arr);

        reverse(ans);
    }
}
