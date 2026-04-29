
import java.util.Scanner;

public class PresentQuery {
    static int[] MakeFrequencyArrays(int[] arr){
        int[] freq=new int[100005];
        for(int i=0; i<arr.length; i++){
            freq[arr[i]]++;
        }
        return freq;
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

        int[] freq=MakeFrequencyArrays(arr);

        System.out.println("enter the number of quesrie");
        int q=sc.nextInt();

        while(q>0){
            System.out.println("enter the number to be search");
            int x=sc.nextInt();

            if(freq[x]>0){
                System.out.println("number is present");
            }
            else System.out.println("not present");
             q--;
        }
    }
}