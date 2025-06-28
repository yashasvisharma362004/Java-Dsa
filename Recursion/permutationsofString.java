public class permutationsofString {

    public static void findPermutation(String str,String ans){
        // base case
        if(str.length() == 0){
            System.out.print(ans);
            return;
        }

        // recursion
        for(int i=0;i<str.length();i++){
            char curr = str.charAt(i);
            // ab curr char ko string se remove karna hai
            //"abcde" => "ab"+"de" = "abde" // hmne c yha se gayab kar diya
            String Newstr = str.substring(0, i) + str.substring(i+1);
            findPermutation(Newstr, ans+curr);
        }
    }
    public static void main(String args[]){
        String str = "abc";
         findPermutation(str, "" );
         System.out.println("\n");
    }
}
// time complexity O(n*n!)
