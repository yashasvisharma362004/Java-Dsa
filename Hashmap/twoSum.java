import java.util.*;
class twoSum{
    public static int[] pairSum(int arr[],int k){
        //return the indices of elements
        int n = arr.length;
        HashMap<Integer,Integer>map = new HashMap<>();
        int ans[] = {-1};
        for(int i=0;i<n;i++){
            int compliment = k-arr[i];
            if(map.containsKey(compliment)){
                //means pair mil gya
                ans = new int[]{i,map.get(compliment)};
                return ans;
            }
           map.put(arr[i],i);
        }
        return ans;
    }
    public static void main(String srgs[]){
        int arr[] = {1,3,5,18,4,2,6};
        int k = 10;
       System.out.println(pairSum(arr,k));
    }
}