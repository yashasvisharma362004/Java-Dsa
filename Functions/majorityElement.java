import java.util.*;
public class majorityElement {
    public static int duplicateElement(int[] arr,int n){
        int ans = 0;
        for(int i=0;i<n;i++){
            ans = ans^arr[i];
        }
        for(int i=1;i<n;i++){
            ans = ans^i;
        }
        return ans;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
       int  n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println(duplicateElement(arr,n));
    }

}
