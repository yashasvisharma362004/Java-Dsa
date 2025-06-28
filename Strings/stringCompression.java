import java.util.*;
// public class stringCompression {

// // append se solve karna h best time complexity ke sath
// public static String compress(String str){
//     String newStr = "";
//     Integer count = 1; // hum integer likhenege kyuki hume baad mein string mein convert karna hai
//     for(int i=0;i<str.length();i++){
//         if(i<str.length()-1 && str.charAt(i) == str.charAt(i+1)){
//             count++;
//             i++;
//         }
//         newStr += str.charAt(i); // agar a ke b h to upar wala loop chale ga hi nhi aur sidha string print hoti rahegi
//         if(count > 1){
//             newStr += count.toString(); // jo hmare paas count aaya tha usko string mein convert kar diya
//         }
//     }

//     return newStr;
// }
//     public static void main(String args[]){
//         String str = "aaabbd";
//         System.out.println(compress(str));
//     }
// }
 
//method 2 we use stringBuilder
public class stringCompression{
    public static String stringCompression(String str){
        StringBuilder sp = new StringBuilder();
        int count = 1;
        for(int i = 0;i<str.length();i++){
            if(i < str.length() -1 && str.charAt(i) == str.charAt(i+1)){
                count++;
                //i++;
            }else{
                sp.append(str.charAt(i));
                if(count > 1){
                    sp.append(count);
                }
                count = 1;
            }

        }
        return sp.toString();
    }
    public static void main(String args[]){
        String str = "aaabbcdd";
        System.out.println(stringCompression(str));
    }
}