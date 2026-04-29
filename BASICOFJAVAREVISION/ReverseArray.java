public class ReverseArray {
    public static void main(String[] args) {
        int[] arr={1,23,54,26,78,65,44,52};
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
        // for(int i=arr.length-1; i>=0; i--){
        //     System.out.print(arr[i]+" ");
        // }
       int n=arr.length;
       int[] brr=new int[n];
       
       for(int i=0; i<n; i++){
        brr[i]=arr[n-1-i];
       }

       for(int i=0; i<n; i++){
        System.out.print(brr[i]+" ");
       }
    }
}
