import java.util.*;
import java.util.LinkedList;
public class firstMinsliding {

    // public static void firstNegElements(int arr[],int n ,int k){
    //     boolean flag;

    //     for(int i=0;i<(n-k+1);i++){
    //         flag = false;
    //         for(int j=0;j<=k;j++){
    //             if(arr[i+j] < 0){//neg present hai
    //                 System.out.println(arr[i+j] + " ");
    //                 flag = true;
    //                 break;
    //             }
    //         }
    //          if(!flag){
    //              System.out.print("0" + " ");
    //          }
    //the time complexity of the code is(n*(n-k+1)) means O(n*k)

    //     }
    // }

    public static List firstNegElements(int arr[],int n,int k){
        Queue<Integer>q = new LinkedList<>();
        List<Integer>result = new ArrayList<>();
        for(int i=0;i<n;i++){
            if(arr[i] < 0){
                q.add(i);//index add karna hai
            }
        }
        for(int i=0;i<n-k+1;i++){
            // loop vha tak chalega jha tk result ki length hai
            if(q.size() > 0 && q.peek() < i)q.remove();

            if(q.size() > 0 && q.peek() <= i+k-1){
                result.add(arr[q.peek()]);
            }
            else if(q.size() == 0)result.add(0);
            else result.add(0);
        }
        return result;
 
    }

    public static void main(String[] args) {
        int arr[] = {12, -1, -7, 8, -15, 30, 16, 28};
        int n = arr.length;
        int k = 3;
        System.out.println(firstNegElements(arr, n, k));
    }
}
