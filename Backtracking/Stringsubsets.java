// public class Stringsubsets {

//     public static void findsubsets(String str,String ans,int idx){

//         // base case
//         if(idx == str.length()){
//             if(ans.length()==0){
//                 System.out.println("[]");
//             }
//             else{
//                 System.out.println(ans);
//             }
//             return;
//         }
//         //hum har ek character p jake puchenge ki vo add hoga ya nhi
//         //Yes choice
//         findsubsets(str,ans+str.charAt(idx),idx+1);
//         // No choice
//         // add hone k liye mna kar rha h
//         findsubsets(str, ans, idx+1);
//     }
//     public static void main(String args[]){
//         String str = "abc";
//         findsubsets(str,"",0);

//     }
// }

// for array
import java.util.*;

class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        result.add(new ArrayList<>()); // Start with an empty subset

        // Iterate over each element in nums
        for (int num : nums) {
            int size = result.size();
            
            // Generate new subsets by adding `num` to existing subsets
            for (int i = 0; i < size; i++) {
                List<Integer> newSubset = new ArrayList<>(result.get(i));
                newSubset.add(num);
                result.add(newSubset);
            }
        }
        
        return result;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        int[] nums = {1, 2, 3};
        List<List<Integer>> subsets = sol.subsets(nums);

        // Print all subsets
        for (List<Integer> subset : subsets) {
            System.out.println(subset);
        }
    }
}

