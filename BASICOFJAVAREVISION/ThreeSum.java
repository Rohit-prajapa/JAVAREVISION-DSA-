
import java.util.Scanner;

public class ThreeSum {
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

        int target;
        System.out.println("enter the target element ");
        target=sc.nextInt();

        int ans=0;
        for(int i=0; i<arr.length; i++){
            for(int j=i+1; j<arr.length; j++){
                for(int k=j+i; k<arr.length; k++){
                    if(arr[i]+arr[j]+arr[k]==target) ans++;
                } 
            }
        }
        System.out.println(ans+" ");
    }
}
