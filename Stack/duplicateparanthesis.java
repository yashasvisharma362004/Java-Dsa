import java.util.*;
 public class duplicateparanthesis {
    public static boolean isDuplicate(String str){
        Stack<Character>s = new Stack<>();
        int n = str.length();
        for(int i=0;i<n;i++){
            char ch = str.charAt(i);
            //closing condn dekh leta hu
            if(ch == ')'){//closing condn fixed h
                int count = 0;
                while(s.peek() != '('){ // jab tak merko pair nhi mil jata
                    s.pop();
                    count++;
                }
                if(count < 1){
                    return true;//means duplicate present hai
                }
                else{
                    s.pop();//opening wale pair ko while condn se bahar aa gya
                }
            }
            else{
                //opening ki condn
                s.push(ch);
            }
        }
            return false;
    }
    public static void main(String args[]){
        String str = "(((a+b) + (c))";
        String str1 = "((a+b))";//true
        String str2 = "(a-b)";//false
        System.out.println(isDuplicate(str1));
    }
 }
