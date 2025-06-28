import java.util.*;
public class StockSpan {    
static class pair{
    int first;
    int second;
    pair(int first,int second){
        this.first = first;
        this.second = second;
    }
}
    public static void main(String args[]){
        int arr[] = {100,80,60,70,60,75,85};
        Stack<pair>s = new Stack<>();
        // same jaise maine greater in left nikala tha vaise hi karo
        int n = arr.length;
        int res[] = new int[n];
        for(int i=0;i<n;i++){
            while(!s.isEmpty() && s.peek().first <= arr[i]){
                s.pop();//index dal dunga
            }
            if(s.isEmpty()){
                res[i] = -1;
            }
            else{
                res[i] = s.peek().second;//store index not the value
            }
            s.push(new pair (arr[i],i));
        }
        for(int i=0;i<res.length;i++){
            res[i] = i-res[i];
        }
        for(int i=0;i<n;i++){
            System.out.print(res[i] + " ");
        }
    }
}
