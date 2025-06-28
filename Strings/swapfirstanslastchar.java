import java.util.StringTokenizer;
public class swapfirstanslastchar {
    public static String swapFirstLastChar(String str) {
      StringTokenizer st = new StringTokenizer(str," ");
        StringBuilder result = new StringBuilder();
        
        //process each word
        while(st.hasMoreTokens()){
            String word = st.nextToken();
            if(word.length() > 1){
                // swap first and last character
                char first = word.charAt(0);
                char last = word.charAt(word.length()-1);
                String middle = word.substring(1,word.length()-1);
                result.append(last).append(middle).append(first);
            }
            else{
                // if word length is 1 so keep as it is
                result.append(word);
            }
            if(st.hasMoreTokens()){
                result.append(" ");
            }
        }
       return result.toString();
      
    }
    public static void main(String args[]){
        String[] testCases = {
            "Code Quotient",
            "Get better at coding"
        };

        // Process each test case
        for (String testCase : testCases) {
            System.out.println(swapFirstLastChar(testCase));
        }
    }
}
