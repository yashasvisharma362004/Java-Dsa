//package Array;
import java.util.*;
public class printPairs {
    public static void printPairs(int arr[]){
        // in this we use nested loops concept
        int n = arr.length;
        for(int i=0;i<n;i++){
            int curr = arr[i];
            for(int j=i+1;j<n;j++){
                System.out.println("(" + curr + "," + arr[j] + ") ");
            }
            System.out.println();
        }
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of an array:");
        int n = sc.nextInt();
        int arr[] = new int[n];
       
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        printPairs(arr);
    }
}
