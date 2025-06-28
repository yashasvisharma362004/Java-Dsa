import java.util.*;
public class validParanthesis {
    public static boolean isValid(String str){
        int n = str.length();
        Stack<Character>s = new Stack<>();
        for(int i=0;i<n;i++){
            char ch = str.charAt(i);
            // opening
            if(ch == '(' || ch == '{' || ch == '['){
                s.push(ch);
            }
            else{
                //closing 
                //to check kar lo pair ban rha h ya nhi agar pair ban gya to pop kar do varna yahi se return false kar do
                if(s.isEmpty()){//agar kuch bhi push nhi hua sare closing hi hai
                    return false;
                }
                if((s.peek() == '(' && ch == ')')//()
                || (s.peek() == '{' && ch == '}')//{}
                || (s.peek() == '[' && ch == ']')){//[]
                    s.pop();
                    }else{
                        return false;
                    }
            }
        }
        if(s.isEmpty()){
            return true;
        }else{
            return false;
        }
    }
    public static void main(String args[]){
        String str = "({})(]";//true
        System.out.println(isValid(str));
    }
}

// class Solution {
//     static boolean isBalanced(String s) {
//         // Counters for the different types of brackets
//         int openParenCount = 0;
//         int openBraceCount = 0;
//         int openBracketCount = 0;
        
//         // Traverse the string character by character
//         for (int i = 0; i < s.length(); i++) {
//             char ch = s.charAt(i);
            
//             // Increment counters for opening brackets
//             if (ch == '(') {
//                 openParenCount++;
//             } else if (ch == '{') {
//                 openBraceCount++;
//             } else if (ch == '[') {
//                 openBracketCount++;
//             }
//             // Decrement counters for closing brackets and check balance
//             else if (ch == ')') {
//                 if (openParenCount == 0) {
//                     return false; // No matching opening parenthesis
//                 }
//                 openParenCount--;
//             } else if (ch == '}') {
//                 if (openBraceCount == 0) {
//                     return false; // No matching opening brace
//                 }
//                 openBraceCount--;
//             } else if (ch == ']') {
//                 if (openBracketCount == 0) {
//                     return false; // No matching opening bracket
//                 }
//                 openBracketCount--;
//             }
//         }
        
//         // All counters must be zero for the string to be balanced
//         return openParenCount == 0 && openBraceCount == 0 && openBracketCount == 0;
//     }

//     public static void main(String[] args) {
//         // Test cases
//         System.out.println(isBalanced("{[()]}"));  // true
//         System.out.println(isBalanced("{[(])}"));  // false
//         System.out.println(isBalanced("{{[[(())]]}}"));  // true
//         System.out.println(isBalanced("((()))"));  // true
//         System.out.println(isBalanced("(()"));  // false
//     }
// }

