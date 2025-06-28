import java.util.*;
class longestconsecutiveelements{
    public static int longestConsecutivesub(int arr[]){
        HashSet<Integer>st = new HashSet<>();
        for(int num : arr)st.add(num);
        int maxStreak = 0;
        for(int num : st){//traverse in set
            if(!st.contains(num-1)){//num is starting pt of the subseq
                int currNum = num;
                int currStreak = 1;//length of current consecutive sequence
                while(st.contains(num+1)){
                    currStreak++;
                    currNum++;
                }
                maxStreak = Math.max(currStreak,maxStreak);
            }
        }
        return maxStreak;
    }
    public static void main(String args[]){
        int arr[] = {1,2,200,100,3,4};
        longestConsecutivesub(arr);
    }
}