import java.util.*;
public class bintoDeci {

    public static int bintoDec(int binNum){
        int pow = 0;
        int decNum = 0;
        while(binNum > 0){
            int lastDigit = binNum%10;
            decNum = decNum + (lastDigit* (int)Math.pow(2,pow));
            pow++;
            binNum = binNum/10;
        }
        return decNum;
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int result = bintoDec(n);
        System.out.println(result);
    }
}
