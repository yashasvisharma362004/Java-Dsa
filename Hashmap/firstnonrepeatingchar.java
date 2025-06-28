import java.util.*;
public class firstnonrepeatingchar {

    public static char firstNonRepeatingChar(String str){
        HashMap<Character,Integer>freq = new HashMap<>();
        
        for(char c : str.toCharArray()){
            freq.put(c,freq.getOrDefault(c,0)+1);
        }
        for(char c : str.toCharArray()){
            if(freq.get(c) == 1){
                return c;
            }
        }
        return '\0';
    }
    public static void main(String args[]){
        String str = " abcabefge";
        char ch = firstNonRepeatingChar(str); 
        System.out.println(ch);
    }
}
