import java.util.*;
public class rectangleHistogram {

    static class pair{
        int first;
         int second;
         pair(int first,int second){
            this.first = first;
            this.second = second;
         }
    }
    public static void main(String args[]){
        //int arr[] = {6,2,5,4,5,1,6};
        //int arr[] = {2,1,5,6,2,3};
        int arr[] = {2,4};

        int n = arr.length;
        Stack<pair>stA = new Stack<>();
        Stack<pair>stB = new Stack<>();

        int left[] = new int[n];//it stores the indices of NSL
        int right[] = new int[n];//it stores the indices of NSR

        //first we find next smaller in left
        for(int i=0;i<n;i++){
            while(!stA.isEmpty() && stA.peek().first > arr[i]){
                stA.pop();
            }
            if(stA.isEmpty()){
                left[i] = -1;
            }
            else{
                left[i] = stA.peek().second;
           }
            stA.push(new pair(arr[i],i));
        }

        // ab m next smaller nikal leta hu right mein
        for(int i=n-1;i>=0;i--){
            int pseudo = 7;
            while(!stB.isEmpty() && stB.peek().first > arr[i]){
                stB.pop();
            }
            if(stB.isEmpty()){
                //right[i] = pseudo;//maine assume kar liya ki uske baad km hi h
                //yha m likh skta hu 
                right[i] = n;
            }
            else{
                right[i] = stB.peek().second;
            }
            stB.push(new pair(arr[i],i));
        }
        int width[] = new int[n];
        int area[] = new int[n];
        for(int i=0;i<n;i++){
            width[i] = right[i]-left[i] - 1;
        }
        for(int i=0;i<n;i++){
            area[i] = width[i]*arr[i];
        }
        int max = area[0];
        for(int i=1;i<n;i++){
            if(area[i] > max){
                max = area[i];
            }
        }
        System.out.println(max);
    }
}
