import java.util.*;
class TrappedRainWater{
    public static int TrappedWater(int arr[]){
        int n = arr.length;
        int maxL[] = new int[n];
        maxL[0] = arr[0];
        int maxR[] = new int[n];
        maxR[n-1] = arr[n-1];
       // calculating maxL
       for(int i=1;i<n;i++){
        maxL[i] = Math.max(maxL[i-1],arr[i]);
       } 
       //calculate maxR
       for(int i=n-2;i>=0;i--){
            maxR[i] = Math.max(maxR[i+1],arr[i]);
       }
       int trappedwater = 0;
       //loop
       for(int i=0;i<n;i++){
        int waterLevel = Math.min(maxL[i],maxR[i]);

        //trapped water 
        trappedwater += waterLevel - arr[i];
       }
       return trappedwater;
    }
    public static void main(String args[]){
        int arr[] = {0,1,0,2,1,0,1,3,2,1,2,1};
        System.out.println(TrappedWater(arr));
    }
}