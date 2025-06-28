public class Stringpermutation {

        public static void findPermutations(String str, String ans){
            //base case
            if(str.length() == 0){
                System.out.println(ans);
                return;
            }

            //recursion
            //str wali string mein se remove karta rahunga and ans mein dalta rahunga
            for(int i=0;i<str.length();i++){
                char curr = str.charAt(i);
                //"abcde" => "ab" + "de" = "abde" c ko maine ans mein dal diya
                String newStr = str.substring(0,i) + str.substring(i+1,str.length());
                findPermutations(newStr,ans+curr);
            }

        }
    public static void main(String[] args) {
        String str = "abc";
        // permutation hote h mere pass n fact ke equal 
        findPermutations(str,"");
    }
}
