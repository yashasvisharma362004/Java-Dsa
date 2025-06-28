import java.util.*;
public class isomorphicStrings {

    public static boolean isIsomorphic(String s,String t){
        // length are equal uska koi panga nhi hai
        HashMap<Character,Character>map = new HashMap<>();
        HashSet<Character>st = new HashSet<>();
        for(int i=0;i<s.length();i++){
            Character sCh = s.charAt(i);
            Character tCh = t.charAt(i);

            if(map.containsKey(sCh)){//s ke char ko hum key rakh rahe h aur t walo ko values
                if(map.get(sCh) != tCh) return false; // s ke corresponding hamesa jo value h tch ke equal hogi agar nhi h to return false
            }
            // else if(map.containsValue(tCh)){//x ko phele a se map kiya hua tha lekin ab x ko kisi aur k sath map kar rahe hai
            //     return false;//do char ek single cheez ko map nhi kar skte
            else if(st.add(tCh)){
                return false;
        }
            else{
                map.put(sCh,tCh);
                st.add(tCh);
            }
        }
        return true;
    }
    public static void main(String[] args) {
        String s = "aabc";
        String t = "xtyz";
        System.out.println(isIsomorphic(s,t));
        // time complexity of the code is contains value ki tc is O(n)
        //hashSet ka contains fun O(1) mein hota h ek aur val ki jagah sirf ek cheez jati hai
    }
}
