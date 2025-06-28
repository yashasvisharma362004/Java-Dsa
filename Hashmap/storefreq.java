import java.util.*;
public class storefreq {
    public static void main(String[] args) {
        int arr[] = {1,2,5,1,4,4,6,4,4,4,2};
        Map<Integer,Integer>freq = new HashMap<>();
        for(int el : arr){
            if(!freq.containsKey(el)){
                freq.put(el, 1);
            }
            else{
                freq.put(el, freq.get(el)+1);
            }
        }
    System.out.println("frequency map:");
    System.out.println(freq.entrySet());
    int maxFreq = -1;
    int ansKey = -1;
    for(var e : freq.entrySet()){
        if(e.getValue() > maxFreq){
            maxFreq = e.getValue();
            ansKey = e.getKey();
        }
    }
    System.out.printf("%d has max freq and it occurs %d times",ansKey,maxFreq);
    }
}
