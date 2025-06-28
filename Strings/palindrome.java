//package Strings;
import java.util.*;
public class palindrome {

    public static boolean isPalindrome(String str){
        // // time complexity O(n)
        // int n = str.length();
        // for(int i=0;i<n/2;i++){
        //     if(str.charAt(i) != str.charAt(n-i-1)){
        //         return false;
        //     }
        // }
        // return true;
        int left = 0;
        int n = str.length();
        int right = n-1;
        while(left < right){
            if(str.charAt(left) != str.charAt(right)){
                return false;
            }
        }
        return true;

    }
    public static void main(String args[]){ 
        String str = "naman";
        System.out.println(isPalindrome(str));

    }
}
