public class Reverse2 {
    public static void main(String[] args) {
        int[] arr={45,76,56,22,19,78,20};
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }

        int n=arr.length;
        int[] brr=new int[n];
        for(int i=0; i<arr.length; i++){
            brr[i]=arr[n-1-i];
        }
        System.out.println();
        for(int i=0; i<n; i++){
            System.out.print(brr[i]+" ");
        }
    }

}
