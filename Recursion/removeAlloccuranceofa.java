import java.util.*;
public class removeAlloccuranceofa {

    //reverse fun without idx parameter
    public static String reverse1(String s){
        if(s.length() == 0){
            return "";
        }
        String smallAns = reverse1(s.substring(1));
        return smallAns + s.charAt(0);
    }

    public static String reverse(String s,int idx){
        if(idx == s.length()){
            return "";
        }
        //StringBuilder ans = new StringBuilder();
        //first char ko last mein append kar denge idx+1 ke liye call kar dunga
       String smallAns = reverse(s, idx+1);
        return smallAns + s.charAt(idx);

    }

    public static String removeallOccurence(String s,int idx){
        //remove all occurence of a from string using recursion
        StringBuilder ans = new StringBuilder();

        //base case
        //agar empty string mil jaye or idx == n
        if(idx == s.length()){
            return "";
        }

        String smallAns = removeallOccurence(s, idx+1);

        char curr = s.charAt(idx);
        if(curr != 'a'){
            return curr + smallAns;
        }else{
            return smallAns;
        }
//time comp of code is O(n2)

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter string:");
        String s = sc.nextLine();
        System.out.println(s);

       // System.out.println(s.substring(2,7));
       //iterative approach
    //    StringBuilder result = new StringBuilder();
    //    for(int i=0;i<s.length()-1;i++){
    //     char curr = s.charAt(i);
    //     if(curr != 'a'){
    //         result.append(curr);
    //     }
    //    }
    //    System.out.println(result.toString());

   // System.out.println(removeallOccurence(s, 0));


   //call the reverse fun
  // System.out.println(reverse(s, 0));
   System.out.println(reverse1(s));
    }
}
