import java.util.*;
public class maxOccurancechar {

    public static char highestOccuringchar(String str){
        int[] freq = new int[256];
        // freq array ke ander hum sab ki freq store karva lenge kon kitni baar aa rha h 
        //256 size isliye liya h kyuki max ASII of a char 256 hi ho skti h
        // freq = [1,2,1,4,2] means jo 4 h vo mera max char h usko return kar do
        char c = ' ';
        int maxCount = str.charAt(0);
        for(int i=0;i<str.length();i++){
            freq[str.charAt(i)] += 1;//+1 kar dunga 
            if(maxCount < freq[str.charAt(i)]){
                maxCount = freq[str.charAt(i)];
                c = str.charAt(i);//ye merko return karna h
            }
        }
        return c;
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        System.out.println(highestOccuringchar(str));
    }
}
