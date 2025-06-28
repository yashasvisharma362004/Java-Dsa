//package ArrayList;
import java.util.*;

public class pairSum {
    // public static boolean pairSum1(ArrayList<Integer>list,int target){
    //     for(int i=0;i<list.size();i++){
    //         for(int j = i+1;j<list.size();j++){
    //             if(list.get(i) + list.get(j) == target){
    //                 return true;
    //             }
    //         }
    //     }
    //     return false;
//}


    public static boolean pairSum(ArrayList<Integer>list,int target){
        int lp = 0;
        int n = list.size();
        int rp = n-1;
        while(lp < rp){
            //case 1
            if(list.get(lp) + list.get(rp) == target){
                return true;
            }
            // case 2
             if(list.get(lp) + list.get(rp) < target){
                lp++;
            }
            // case 3
            else{
                rp--;
            }
        }
        return false;
    }
     

    public static void main(String args[]){
        //brute force -> find all pairs ->O(n2)
        ArrayList<Integer>list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);
        int target = 50;

        //System.out.println(pairSum1(list, target));
        System.out.println(pairSum(list, target));
    }
    
}
// we also use two pointer approach list = [1,2,3,4,5] tergeet = 5 lp -> 1 rp -> 5
// lp + rp < target -> lp++
// lp + rp > target -> rp--
