import java.util.*;
public class anagrams {
    public static void main(String args[]){
        String str1 = "earth";
        String str2 = "heart";

        // first of all to convert it into lowercase bcoz we dont want to check uppercase or lowercase sepeartely
        str1 = str1.toLowerCase();
        str2 = str2.toLowerCase();

        // first check if lengths of both the strings are equal or not
        if(str1.length() == str2.length()){
            // convert strings into char Array
            char[] str1charArray = str1.toCharArray();
            char[] str2charArray = str2.toCharArray();
            //sort the arrays
            Arrays.sort(str1charArray);
            Arrays.sort(str2charArray);

            //check if the sorted arrays are identical or not
            boolean result = Arrays.equals(str1charArray,str2charArray);
            if(result){
                System.out.println(str1 + " and " + str2 + " are anagrams of each other");
            }
            else{
                System.out.println(str1 + " and " + str2 + "are not anagrams of each other");
            }
        }
        else{
            System.out.println(str1 + "and" + str2 + "are not anagrams of each other");
        }
    }
}
