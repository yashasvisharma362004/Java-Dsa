public class countPalindrome {

    public static boolean isPalindrome(String str){
        int s = 0;
        int e = str.length()-1;
        while(s<e){
            if(str.charAt(s) != str.charAt(e)){
                return false;
            }
            s++;
            e--;
        }
        return true;
    }
    public static void main(String args[]){
        String str = "abccbc";
        int count = 0;
        String substr = "";
        int n = str.length();
        for(int i=0;i<n;i++){
            for(int j = i+1;j<=n;j++){  
                substr = str.substring(i, j);
                if(isPalindrome(substr)){
                    count++;
                }

            }
        }
        System.out.println(count);
       
    }
}
