//package Array;
// import java.util.*;
// public class atLeasttwice {

//     public boolean containsDuplicate(int nums[]){
//         int n = nums.length;
//         for(int i=0;i<n;i++){
//             for(int j = i+1;j<n;j++){
//                 if(nums[i] == nums[j]){
//                     return true;
//                 }
//             }
//         }
//         return false;
//     }
//    public static void main(String args[]){
//     atLeasttwice obj = new atLeasttwice();
//     int nums[] = {1,2,3,4,2};
//     //int n = nums.length;
//     System.out.println(obj.containsDuplicate(nums));
//    }
// }


import java.util.*;
public class atLeastwice{

    public boolean containsDuplicate(int nums[]){
        HashSet<Integer> set = new HashSet<>();
        for(int i=0;i<nums.length;i++){
            if(set.contains(nums[i])){
                return true;
            }else{
                set.add(nums[i]);
            }
        }
        return false;
    }
    public static void main(String args[]){
        atLeastwice obj = new atLeastwice();
        int nums[] = {1,2,3,4,2};
        System.out.println(obj.containsDuplicate(nums));
    }
}