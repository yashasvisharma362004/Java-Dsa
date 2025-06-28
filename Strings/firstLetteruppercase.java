import java.util.*;
public class firstLetteruppercase {

    public static String toUpperCase(String str){
        // sabse phele first char ko uppercase kar deta hu
        StringBuilder sb = new StringBuilder("");
        char ch = Character.toUpperCase(str.charAt(0));//Character is inbuilt fun in java
        sb.append(ch);// sb ke ander append kar do

        for(int i=1;i<str.length();i++){
            if(str.charAt(i) == ' ' && i < str.length()){// i<str.length() es se hum check kar rahe h ki space ke baad koi char h bhi k nhi
                sb.append(str.charAt(i));
                i++;// spaces ko append kar liya
                sb.append(Character.toUpperCase(str.charAt(i)));
            }else{
                sb.append(str.charAt(i));//agar aisa kuch nhi h to jo bhi h empty space h us ko copy kar do
            }
        }
        return sb.toString();

    }// time complexity O(n)
    public static void main(String args[]){
        String str = "i am yashasvi and my village is mandholi khurd";
        System.out.println(toUpperCase(str));
    }
}
