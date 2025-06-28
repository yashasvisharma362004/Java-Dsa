import java.util.*;
public class goodstring {

    static boolean is_good_string(String str,int si,int ei){
        while(si <= ei){
            if(str.charAt(si) != 'a' && str.charAt(si) != 'e' && str.charAt(si) != 'i' && str.charAt(si) != 'o' && str.charAt(si) != 'u'){
                return false;
            }
        si++;
        }
        return true;
    }
    public static void main(String args[]){  
       Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        int maxLen = 0;
        for(int si = 0;si<str.length();si++){
            for(int ei=si;ei<str.length();ei++){
                if(is_good_string(str, si, ei)){
                    int len = ei-si+1;
                    if(len > maxLen){
                        maxLen = len;
                    }
                }
            }
        }
        System.out.println(maxLen);
        }

    }
    