
import java.util.Scanner;

public class Prectics14 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int[] marks={100,95,85,21,17,71,36,35};
        int n=marks.length;
        for(int i=0; i<n; i++){
            if(marks[i]<=35) System.out.print(i+" ");
        }
    }
}
