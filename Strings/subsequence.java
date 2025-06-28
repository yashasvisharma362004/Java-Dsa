import java.util.*;
public class subsequence {
        // Return true if the str2 is a subsequence of str1, else return false
        static boolean strSubsequence(String str1, String str2) {
          int i=0;
            int j = 0;
            while(i<str1.length() && j<str2.length()){
                if(str1.charAt(i) == str2.charAt(j)){
                    j++;//agarmatch ho gya to j ko aage badha do
                }
                i++;
            }
           return j == str2.length();
        }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        String str1 = sc.nextLine();
        String str2 = sc.nextLine();
        System.out.println(strSubsequence(str1,str2));
    }
}
