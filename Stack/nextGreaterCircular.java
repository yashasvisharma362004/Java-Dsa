import java.util.*;
public class nextGreaterCircular {
    public static void main(String args[]){
        int arr[] = {4,12,5,3,1,2,5,3,1,2,4,6};
        Stack<Integer>s = new Stack<>();
        int n = arr.length;
        int[] nextGreater = new int[n];
        for(int i = 2*n-1;i>=0;i--){
        while(!s.isEmpty() && arr[s.peek()] <= arr[i%n]){ // thoda sa change h loop jo h vo chaleha 2*n-1 se doo barr cover karega
            //i%n inste  ad of i
            s.pop();
        }
        if(i<n){
          nextGreater[i] = s.isEmpty()?-1:arr[s.peek()];
        }
        s.push(i%n);
    }

    for(int i=0;i<n;i++){
        System.out.print(nextGreater[i]+" ");
    }
    
    }
}
