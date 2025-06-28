import java.util.*;
public class removeDuplicates {
        // Return the updated string
        static String getDesiredString(String str) {
           StringBuilder result = new StringBuilder();
          result.append(str.charAt(0));//it is always unique
          for(int i=1;i<str.length();i++){
              if(str.charAt(i) != str.charAt(i-1)){
                  result.append(str.charAt(i));
              }
          }
             return  result.toString();
        }
      
      public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
      }
}
