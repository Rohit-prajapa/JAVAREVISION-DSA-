public class Reverse3 {
    public static void print(int[] arr){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
       int[] arr={11,26,54,89,76,37,39};
       int n=arr.length;
        print(arr);

        int i=0, j=n-1;
        while(i<j){
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
            j--;
        }
        print(arr);
        }
    }

