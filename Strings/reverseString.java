public class reverseString {
    static String reverseString(String str) {
        int s = 0;
        int e = str.length()-1;
          char[] result = str.toCharArray();//array mein convert kar diya
          while(s<e){
              char temp = result[s];
              result[s] = result[e];
              result[e] = temp;
              s++;
              e--;
          }
         return new String(result);
        
      }
      
    public static void main(String args[]){
        String str = "yashasvi";
        System.out.println(reverseString(str));
    }
}
